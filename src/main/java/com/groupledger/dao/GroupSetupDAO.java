package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class GroupSetupDAO {

    public int assignmentFor(int lecturerId) throws SQLException {
        String sql = "SELECT id FROM assignments WHERE lecturer_id = ? ORDER BY id DESC LIMIT 1";
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lecturerId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? rs.getInt(1) : -1; }
        }
    }

    public List<String[]> freeStudents(int assignmentId) throws SQLException {
        String sql = """
            SELECT u.id, u.name FROM users u
            WHERE u.role = 'student'
              AND u.id NOT IN (
                SELECT gm.user_id FROM group_members gm
                JOIN project_groups g ON g.id = gm.group_id
                WHERE g.assignment_id = ?)
            ORDER BY u.name
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, assignmentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new String[] { rs.getString(1), rs.getString(2) });
            }
        }
        return list;
    }

    public void createGroup(int assignmentId, String name, int leaderId, List<Integer> memberIds) throws SQLException {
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
            } catch (SQLException e) { con.rollback(); throw e; }
        }
    }
}