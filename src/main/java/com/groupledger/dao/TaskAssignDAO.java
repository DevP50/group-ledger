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
            SELECT u.id,CONCAT(u.name, IF(gm.member_role = 'leader', ' (leader)', ''))
            FROM group_members gm
            JOIN users u ON u.id = gm.user_id
            WHERE gm.group_id = ?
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
            if (count(con, "SELECT COUNT(*) FROM group_members WHERE group_id = ? AND user_id = ?",
                      groupId, memberId) == 0)
                return "That person is not in this group.";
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

    // Each row: member name, assigned points, approved points, contribution percentage.
    public List<String[]> assignedPoints(int groupId) throws SQLException {
        String sql = """
            WITH member_points AS (
                SELECT gm.user_id, u.name,
                       COALESCE(SUM(t.points), 0) AS assigned_points,
                       COALESCE(SUM(CASE
                           WHEN t.status = 'COMPLETED'
                                AND EXISTS (
                                    SELECT 1
                                    FROM task_submissions ts
                                    WHERE ts.task_id = t.id
                                      AND ts.student_id = t.assigned_to
                                      AND ts.review_status = 'APPROVED'
                                )
                           THEN t.points ELSE 0
                       END), 0) AS approved_points
                FROM group_members gm
                JOIN users u ON u.id = gm.user_id
                LEFT JOIN tasks t
                    ON t.group_id = gm.group_id AND t.assigned_to = gm.user_id
                WHERE gm.group_id = ?
                GROUP BY gm.user_id, u.name
            )
            SELECT name, assigned_points, approved_points,
                   CASE
                       WHEN SUM(approved_points) OVER () = 0 THEN 0
                       ELSE ROUND(
                           approved_points * 100.0 / SUM(approved_points) OVER (),
                           2
                       )
                   END AS contribution_percentage
            FROM member_points
            ORDER BY name
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, groupId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new String[] {
                            rs.getString("name"),
                            rs.getString("assigned_points"),
                            rs.getString("approved_points"),
                            rs.getString("contribution_percentage")
                    });
                }
            }
        }
        return list;
    }
}