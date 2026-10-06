package com.groupledger.dao;

import com.groupledger.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public User findByEmail(String email) throws SQLException {//Finds users by their email address. It takes an email as a parameter and returns a User object if found, or null if not found.
        String sql = "SELECT id, name, email, password_hash, role FROM users WHERE email = ?";
        try (Connection con = DBUtil.get();//Gets the database connection/
             PreparedStatement ps = con.prepareStatement(sql)) {//Prepares the SQL statement with the provided email parameter to prevent SQL injection attacks.
            ps.setString(1, email);//this gives a value to the first ? placeholder 
            try (ResultSet rs = ps.executeQuery()) {//Executes the query and returns the result set containing the matching user record(s).
                if (rs.next()) {//Checks if there is a result in the result set. If there is, it means a user with the provided email was found.
                    return new User(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("role"));
                }
            }
        }
        return null;
    }
}