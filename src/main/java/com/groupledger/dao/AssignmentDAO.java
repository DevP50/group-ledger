package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class AssignmentDAO {

    // Classes in the lecturer's own institution
    public List<String[]> classesFor(int lecturerId) throws SQLException {
        String sql = """
            SELECT c.id, c.name
            FROM classes c
            JOIN users u ON u.institution_id = c.institution_id
            WHERE u.id = ?
            ORDER BY c.name
            """; 
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lecturerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()){
                    list.add(new String[] { rs.getString(1), rs.getString(2) });
                }
            }
        }
        return list;
    }

    // Each row: id, title, deadline, class name, number of groups
    public List<String[]> list(int lecturerId) throws SQLException {
        String sql = """
            SELECT a.id, a.title, a.deadline, COALESCE(c.name, '-'),
                   (SELECT COUNT(*) FROM project_groups g WHERE g.assignment_id = a.id)
            FROM assignments a
            LEFT JOIN classes c ON c.id = a.class_id
            WHERE a.lecturer_id = ?
            ORDER BY a.id DESC
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, lecturerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    list.add(new String[] { rs.getString(1), rs.getString(2),
                                            rs.getString(3) == null ? "-" : rs.getString(3),
                                            rs.getString(4), rs.getString(5) });
            }
        }
        return list;
    }

    // Returns null on success, or a message to show.
    public String create(int lecturerId, int classId, String title, String description, String deadline) throws SQLException {
        if (title.isEmpty()) return "Enter a title.";
        boolean allowed = false;
        for (String[] c : classesFor(lecturerId)) if (c[0].equals(String.valueOf(classId))) allowed = true;
        if (!allowed) return "Choose a class from your institution.";

        java.sql.Date date = null;
        if (!deadline.isEmpty()) {
            try { date = java.sql.Date.valueOf(deadline); }
            catch (IllegalArgumentException e) { return "Enter a valid deadline."; }
        }
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO assignments (title, description, deadline, lecturer_id, class_id) VALUES (?, ?, ?, ?, ?)")) {
            ps.setString(1, title);
            ps.setString(2, description);
            if (date == null) ps.setNull(3, Types.DATE); else ps.setDate(3, date);
            ps.setInt(4, lecturerId);
            ps.setInt(5, classId);
            ps.executeUpdate();
        }
        return null;
    }
    // Each row: assignment id, group id, group name, group status
public List<String[]> groupsOf(int lecturerId) throws SQLException {
     String sql = """
        SELECT g.assignment_id, g.id, g.name, g.status
        FROM project_groups g
        JOIN assignments a ON a.id = g.assignment_id
        WHERE a.lecturer_id = ?
        ORDER BY g.id
        """;
    List<String[]> list = new ArrayList<>();
    try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, lecturerId);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                list.add(new String[] { rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4) });
        }
    }
    return list;
  }
}