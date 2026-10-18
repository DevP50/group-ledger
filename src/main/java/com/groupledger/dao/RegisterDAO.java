package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class RegisterDAO {

    // Each row: class id and a label like "Demo Institution - PREPA 2"
    public List<String[]> classOptions() throws SQLException {
        String sql = """
            SELECT c.id, CONCAT(i.name, ' - ', c.name)
            FROM classes c
            JOIN institutions i ON i.id = c.institution_id
            ORDER BY i.name, c.name
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[] { rs.getString(1), rs.getString(2) });
        }
        return list;
    }

    // Returns null on success, or a message to show the user.
    public String registerStudent(String name, String email, String passwordHash, int classId) throws SQLException {
        try (Connection con = DBUtil.get()) {
            int institutionId;
            try (PreparedStatement ps = con.prepareStatement("SELECT institution_id FROM classes WHERE id = ?")) {
                ps.setInt(1, classId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) return "Choose a valid class.";
                    institutionId = rs.getInt(1);
                }
            }
            try (PreparedStatement ps = con.prepareStatement("""
                    INSERT INTO users (name, email, password_hash, role, institution_id, class_id)
                    VALUES (?, ?, ?, 'student', ?, ?)
                    """)) {
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, passwordHash);
                ps.setInt(4, institutionId);
                ps.setInt(5, classId);
                ps.executeUpdate();
            } catch (SQLIntegrityConstraintViolationException e) {
                return "That email is already registered.";
            }
        }
        return null;
    }
}