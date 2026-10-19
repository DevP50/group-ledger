package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class TaskAssignDAO {

    private int count(Connection con, String sql, int... params) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) ps.setInt(i + 1, params[i]);
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); }
        }
    }

    // Members who can receive tasks (everyone in the group except the leader)
    public List<String[]> assignable(int groupId) throws SQLException {
        String sql = """
            SELECT u.id, u.name
            FROM group_members gm
            JOIN users u ON u.id = gm.user_id
            WHERE gm.group_id = ? AND gm.member_role = 'member'
            ORDER BY u.name
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, groupId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(new String[] { rs.getString(1), rs.getString(2) });
            }
        }
        return list;
    }

    // Returns null on success, or a message to show.
    public String addTask(int groupId, int leaderId, String name, int memberId, int points) throws SQLException {
        if (name == null || name.isBlank()) return "Give the task a name.";
        if (points < 1 || points > 100) return "Points must be between 1 and 100.";
        try (Connection con = DBUtil.get()) {
            if (count(con, "SELECT COUNT(*) FROM group_members WHERE group_id = ? AND user_id = ? AND member_role = 'leader'",
                      groupId, leaderId) == 0)
                return "Only the group leader can assign tasks.";
            if (count(con, "SELECT COUNT(*) FROM group_members WHERE group_id = ? AND user_id = ? AND member_role = 'member'",
                      groupId, memberId) == 0)
                return "Tasks can only be assigned to the other members of this group.";
            if (count(con, "SELECT COUNT(*) FROM project_groups WHERE id = ? AND status IN ('IN_PROGRESS','REVISION_REQUIRED')",
                      groupId) == 0)
                return "This group can no longer take new tasks.";
            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO tasks (group_id, name, assigned_to, points, status) VALUES (?, ?, ?, ?, 'PENDING')")) {
                ps.setInt(1, groupId);
                ps.setString(2, name.trim());
                ps.setInt(3, memberId);
                ps.setInt(4, points);
                ps.executeUpdate();
            }
        }
        return null;
    }
}