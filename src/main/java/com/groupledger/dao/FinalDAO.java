package com.groupledger.dao;

import java.sql.*;

public class FinalDAO {

    private int count(Connection con, String sql, int... params) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) ps.setInt(i + 1, params[i]);
            try (ResultSet rs = ps.executeQuery()) {
                 rs.next(); 
                 return rs.getInt(1); 
                }
        }
    }

    public String submitFinal(int groupId, int userId, String link, String notes) throws SQLException {
        try (Connection con = DBUtil.get()) {
            int isLeader = count(con, """
                SELECT COUNT(*) FROM group_members
                WHERE group_id = ? AND user_id = ? AND member_role = 'leader'
                """, groupId, userId);
            if (isLeader == 0) return "Only the group leader can submit.";

            int open = count(con, """
                SELECT COUNT(*) FROM tasks
                WHERE group_id = ? AND status <> 'COMPLETED'
                """, groupId);
            if (open > 0) return "All tasks must be completed first.";

            int assignmentId;
            String status;
            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT assignment_id, status FROM project_groups WHERE id = ?")) {
                ps.setInt(1, groupId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) 
                        return "Group not found.";
                    assignmentId = rs.getInt("assignment_id");
                    status = rs.getString("status");
                }
            }
            if (!status.equals("IN_PROGRESS") && !status.equals("REVISION_REQUIRED"))
                return "This group has already submitted.";

            con.setAutoCommit(false);
            try (PreparedStatement a = con.prepareStatement("""
                    INSERT INTO assignment_submissions
                    (assignment_id, group_id, submitted_by, document_link, notes)
                    VALUES (?, ?, ?, ?, ?)
                    """);
                 PreparedStatement b = con.prepareStatement(
                    "UPDATE project_groups SET status = 'PENDING_LECTURER_APPROVAL' WHERE id = ?")) {
                a.setInt(1, assignmentId); a.setInt(2, groupId); a.setInt(3, userId);
                a.setString(4, link); a.setString(5, notes);
                a.executeUpdate();
                b.setInt(1, groupId);
                b.executeUpdate();
                con.commit();
            } catch (SQLException e) { con.rollback(); throw e; }
        }
        return null;
    }

    public String[] findLatest(int groupId) throws SQLException {
    String sql = """
        SELECT id, document_link, notes, submitted_at
        FROM assignment_submissions
        WHERE group_id = ?
        ORDER BY submitted_at DESC, id DESC
        LIMIT 1
        """;
    try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, groupId);
        try (ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) return null;
            return new String[] { rs.getString("id"), rs.getString("document_link"),
                                  rs.getString("notes"), rs.getString("submitted_at") };
        }
    }
}

public String decide(int groupId, int lecturerId, boolean approve, String feedback) throws SQLException {
    try (Connection con = DBUtil.get()) {
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT status FROM project_groups WHERE id = ?")) {
            ps.setInt(1, groupId);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || !rs.getString("status").equals("PENDING_LECTURER_APPROVAL"))
                    return "This group is not waiting for review.";
            }
        }
        con.setAutoCommit(false);
        try (PreparedStatement a = con.prepareStatement("""
                UPDATE assignment_submissions
                SET status = ?, feedback = ?, reviewed_by = ?, reviewed_at = NOW()
                WHERE group_id = ? AND status = 'PENDING'
                """);
             PreparedStatement b = con.prepareStatement(
                "UPDATE project_groups SET status = ?, feedback = ? WHERE id = ?")) {
            a.setString(1, approve ? "APPROVED" : "CHANGES_REQUESTED");
            a.setString(2, feedback); a.setInt(3, lecturerId); a.setInt(4, groupId);
            a.executeUpdate();
            b.setString(1, approve ? "COMPLETED" : "REVISION_REQUIRED");
            b.setString(2, feedback); b.setInt(3, groupId);
            b.executeUpdate();
            con.commit();
        } catch (SQLException e) { con.rollback(); throw e; }
    }
    return null;
   }
}