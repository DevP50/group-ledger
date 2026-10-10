package com.groupledger.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SubmissionDAO {
    public void create(int taskId, int studentId, String description, String link) throws SQLException {
        String sql = "INSERT INTO task_submissions (task_id, student_id, description, evidence_link) VALUES (?, ?, ?, ?)";
        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            ps.setInt(2, studentId);
            ps.setString(3, description);
            ps.setString(4, link);
            ps.executeUpdate();
        }
    }
}