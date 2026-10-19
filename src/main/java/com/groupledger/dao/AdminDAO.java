package com.groupledger.dao;

import java.sql.*;
import java.util.*;

public class AdminDAO {

    private int count(Connection con, String sql, int id) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1); }
        }
    }

    public List<String[]> institutions() throws SQLException {
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement("SELECT id, name FROM institutions ORDER BY name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new String[] { rs.getString(1), rs.getString(2) });
        }
        return list;
    }

    public List<String[]> classOptions() throws SQLException {
        String sql = """
            SELECT c.id, CONCAT(i.name, ' - ', c.name)
            FROM classes c JOIN institutions i ON i.id = c.institution_id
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

    public String addInstitution(String name) throws SQLException {
        if (name.isEmpty()) return "Enter an institution name.";
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement("INSERT INTO institutions (name) VALUES (?)")) {
            ps.setString(1, name);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            return "That institution already exists.";
        }
        return null;
    }

    public String addClass(int institutionId, String name) throws SQLException {
        if (name.isEmpty()) return "Enter a class name.";
        try (Connection con = DBUtil.get()) {
            if (count(con, "SELECT COUNT(*) FROM institutions WHERE id = ?", institutionId) == 0)
                return "Choose a valid institution.";
            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO classes (institution_id, name) VALUES (?, ?)")) {
                ps.setInt(1, institutionId);
                ps.setString(2, name);
                ps.executeUpdate();
            } catch (SQLIntegrityConstraintViolationException e) {
                return "That class already exists in this institution.";
            }
        }
        return null;
    }

    public String createLecturer(String name, String email, String hash, int institutionId) throws SQLException {//Creates a new lecturer account in the database with the provided name, email, password hash, and institution ID. It checks for valid input and handles potential errors such as duplicate emails or invalid institution IDs.
        try (Connection con = DBUtil.get()) {
            if (count(con, "SELECT COUNT(*) FROM institutions WHERE id = ?", institutionId) == 0)
                return "Choose a valid institution.";
            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users (name, email, password_hash, role, institution_id) VALUES (?, ?, ?, 'lecturer', ?)")) {
                ps.setString(1, name); ps.setString(2, email); ps.setString(3, hash); ps.setInt(4, institutionId);
                ps.executeUpdate();
            } catch (SQLIntegrityConstraintViolationException e) {
                return "That email is already used.";
            }
        }
        return null;
    }

    public List<String[]> users() throws SQLException {
        String sql = """
            SELECT u.id, u.name, u.email, u.role, COALESCE(i.name, '-'), COALESCE(c.name, '-'), u.is_active
            FROM users u
            LEFT JOIN institutions i ON i.id = u.institution_id
            LEFT JOIN classes c ON c.id = u.class_id
            ORDER BY u.role, u.name
            """;
        List<String[]> list = new ArrayList<>();
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                list.add(new String[] { rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                                        rs.getString(5), rs.getString(6), String.valueOf(rs.getInt(7)) });
        }
        return list;
    }

    public String setActive(int userId, boolean active, int adminId) throws SQLException {
        if (userId == adminId) return "You cannot deactivate your own account.";
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement("UPDATE users SET is_active = ? WHERE id = ?")) {
            ps.setInt(1, active ? 1 : 0);
            ps.setInt(2, userId);
            ps.executeUpdate();
        }
        return null;
    }
    
    public String deleteUser(int userId, int adminId) throws SQLException {
        if (userId == adminId) return "You cannot delete your own account.";
        try (Connection con = DBUtil.get()) {
            int used = count(con, "SELECT COUNT(*) FROM group_members WHERE user_id = ?", userId)
                     + count(con, "SELECT COUNT(*) FROM task_submissions WHERE student_id = ?", userId)
                     + count(con, "SELECT COUNT(*) FROM tasks WHERE assigned_to = ?", userId)
                     + count(con, "SELECT COUNT(*) FROM assignments WHERE lecturer_id = ?", userId);
            if (used > 0) return "This account has activity. Deactivate it instead of deleting it.";
            try (PreparedStatement ps = con.prepareStatement("DELETE FROM users WHERE id = ?")) {
                ps.setInt(1, userId);
                ps.executeUpdate();//Saves the changes made to the database by executing the prepared statement, which deletes the user with the specified userId from the users table.
            }
        }
        return null;
    }

    public boolean isActive(int userId) throws SQLException {
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement("SELECT is_active FROM users WHERE id = ?")) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) { 
                return rs.next() && rs.getInt(1) == 1; 
            }
        }
    }
}