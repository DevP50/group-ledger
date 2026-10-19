package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class DashboardDAO {

    // institution name, class name
    public String[] profile(int userId) throws SQLException {
        String sql = """
            SELECT COALESCE(i.name, '-'), COALESCE(c.name, '-')
            FROM users u
            LEFT JOIN institutions i ON i.id = u.institution_id
            LEFT JOIN classes c ON c.id = u.class_id
            WHERE u.id = ?
            """;
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new String[] { rs.getString(1), rs.getString(2) } : new String[] { "-", "-" };
            }
        }
    }

    // id, group name, assignment title, my role, group status
    public List<String[]> groups(int userId) throws SQLException {
        String sql = """
            SELECT g.id, g.name, COALESCE(a.title, '-'), gm.member_role, g.status
            FROM group_members gm
            JOIN project_groups g ON g.id = gm.group_id
            LEFT JOIN assignments a ON a.id = g.assignment_id
            WHERE gm.user_id = ?
            ORDER BY g.id DESC
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    list.add(new String[] { rs.getString(1), rs.getString(2), rs.getString(3),
                                            rs.getString(4), rs.getString(5) });
            }
        }
        return list;
    }

    // id, task name, group name, points, status
    public List<String[]> tasks(int userId) throws SQLException {
        String sql = """
            SELECT t.id, t.name, g.name, t.points, t.status
            FROM tasks t
            JOIN project_groups g ON g.id = t.group_id
            WHERE t.assigned_to = ?
            ORDER BY t.id DESC
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    list.add(new String[] { rs.getString(1), rs.getString(2), rs.getString(3),
                                            rs.getString(4), rs.getString(5) });
            }
        }
        return list;
    }

    // Reports waiting for this user as a leader (never their own work)
    public int pendingReviews(int userId) throws SQLException {
        String sql = """
            SELECT COUNT(*)
            FROM task_submissions s
            JOIN tasks t ON t.id = s.task_id
            JOIN group_members gm ON gm.group_id = t.group_id AND gm.user_id = ? AND gm.member_role = 'leader'
            WHERE s.review_status = 'PENDING' AND s.student_id <> ?
            """;
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, userId);
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); }
        }
    }
}