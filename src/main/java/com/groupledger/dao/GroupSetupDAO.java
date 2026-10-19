package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class GroupSetupDAO {

    // The assignment's class if this lecturer owns it, otherwise -1.
    public int classOf(int assignmentId, int lecturerId) throws SQLException {
        String sql = "SELECT class_id FROM assignments WHERE id = ? AND lecturer_id = ? AND class_id IS NOT NULL";
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, assignmentId);
            ps.setInt(2, lecturerId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getInt(1) : -1; }
        }
    }

    // Active students of the assignment's class who are not yet in a group for this assignment.
    public List<String[]> freeStudents(int assignmentId, int classId) throws SQLException {
        String sql = """
            SELECT u.id, u.name, u.email
            FROM users u
            WHERE u.role = 'student'
              AND u.is_active = 1
              AND u.class_id = ?
              AND u.id NOT IN (
                  SELECT gm.user_id
                  FROM group_members gm
                  JOIN project_groups g ON g.id = gm.group_id
                  WHERE g.assignment_id = ?)
            ORDER BY u.name
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, classId);
            ps.setInt(2, assignmentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new String[] { rs.getString(1), rs.getString(2), rs.getString(3) });
            }
        }
        return list;
    }

    // Returns the new group's id.
    public int createGroup(int assignmentId, String name, int leaderId, List<Integer> memberIds) throws SQLException {
        try (Connection con = DBUtil.get()) {
            con.setAutoCommit(false);
            try {
                int groupId;
                try (PreparedStatement g = con.prepareStatement(
                        "INSERT INTO project_groups (name, assignment_id) VALUES (?, ?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    g.setString(1, name);
                    g.setInt(2, assignmentId);
                    g.executeUpdate();
                    try (ResultSet k = g.getGeneratedKeys()) { k.next(); groupId = k.getInt(1); }
                }
                try (PreparedStatement m = con.prepareStatement(
                        "INSERT INTO group_members (group_id, user_id, member_role) VALUES (?, ?, ?)")) {
                    for (int uid : memberIds) {
                        m.setInt(1, groupId);
                        m.setInt(2, uid);
                        m.setString(3, uid == leaderId ? "leader" : "member");
                        m.executeUpdate();
                    }
                }
                con.commit();
                return groupId;
            } catch (SQLException e) { con.rollback(); throw e; }
        }
    }
}