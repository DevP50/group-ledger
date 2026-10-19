package com.groupledger.dao;

import java.sql.*;

public class SetupDAO {
    public boolean adminExists() throws SQLException {
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM users WHERE role = 'admin'");
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1) > 0;
        }
    }

    public String createAdmin(String name, String email, String hash) throws SQLException {
        if (adminExists()) return "Setup is already complete.";
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO users (name, email, password_hash, role) VALUES (?, ?, ?, 'admin')")) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, hash);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            return "That email is already used.";
        }
        return null;
    }
}