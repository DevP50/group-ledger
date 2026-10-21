package com.groupledger.dao;
import com.groupledger.model.Submission; 
import java.sql.ResultSet; 
import java.util.List;
import java.util.ArrayList;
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

    public List<Submission>findPendingByGroup(int groupId, int excludeUserId) throws SQLException {
         String sql = "SELECT s.id, s.task_id, t.name, s.student_id, u.name AS student_name, s.description, s.evidence_link, s.submitted_at "
                    + "FROM task_submissions s "
                    + "JOIN tasks t ON s.task_id = t.id "
                    + "JOIN users u ON s.student_id = u.id "
                    + "WHERE t.group_id = ? AND s.student_id != ? AND s.review_status = 'PENDING' "
                    + "ORDER BY s.submitted_at DESC";
         List<Submission> list = new ArrayList<>();
         try (Connection con = DBUtil.get();
              PreparedStatement ps = con.prepareStatement(sql)){
                ps.setInt(1,groupId);
                ps.setInt(2, excludeUserId);//This line sets the value of the second parameter in the SQL query to the value of excludeUserId. It ensures that the query will exclude submissions made by the user with this ID.(Which is the leader of the group) preventing them from seeing their own submissions in the pending list.
                try(ResultSet rs = ps.executeQuery()) {
                    while(rs.next()){
                        list.add(new Submission(rs.getInt("id"),
                                                rs.getInt("task_id"),
                                                rs.getString("name"),
                                                rs.getInt("student_id"),
                                                rs.getString("student_name"),
                                                rs.getString("description"),
                                                rs.getString("evidence_link"),
                                                rs.getTimestamp("submitted_at")));
                    }
                }

              }
              return list;
    }

  public boolean canReview(int subId, int userId) throws SQLException {
    String sql = """
        SELECT COUNT(*)
        FROM task_submissions s
        JOIN tasks t ON t.id = s.task_id
        JOIN group_members gm ON gm.group_id = t.group_id
        WHERE s.id = ?
          AND gm.user_id = ?
          AND gm.member_role = 'leader'
          AND s.student_id <> ?
          AND s.review_status = 'PENDING'
        """;
    try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, subId);
        ps.setInt(2, userId);
        ps.setInt(3, userId);
        try (ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1) > 0;
        }
    }
}

    public Submission findById(int id) throws SQLException {
     String sql = "SELECT s.id, s.task_id, t.name AS task_name, s.student_id, u.name AS student_name, "
      + "s.description, s.evidence_link, s.submitted_at FROM task_submissions s "
      + "JOIN tasks t ON t.id = s.task_id JOIN users u ON u.id = s.student_id WHERE s.id = ?";
     try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        try (ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) return null;
            return new Submission(rs.getInt("id"), rs.getInt("task_id"), rs.getString("task_name"),
                rs.getInt("student_id"), rs.getString("student_name"), rs.getString("description"),
                rs.getString("evidence_link"), rs.getTimestamp("submitted_at"));
        }
    }
  }

  
  
  public void decide(int subId, int taskId, boolean approve, int reviewerId, String feedback) throws SQLException {
    try (Connection con = DBUtil.get()) {
        con.setAutoCommit(false);
        try (PreparedStatement a = con.prepareStatement(
                "UPDATE task_submissions SET review_status=?, reviewed_by=?, reviewed_at=NOW(), feedback=? WHERE id=?");
             PreparedStatement b = con.prepareStatement("UPDATE tasks SET status=? WHERE id=?")) {
            a.setString(1, approve ? "APPROVED" : "REJECTED");
            a.setInt(2, reviewerId); a.setString(3, feedback); a.setInt(4, subId);
            a.executeUpdate();
            b.setString(1, approve ? "COMPLETED" : "REVISION_REQUIRED");
            b.setInt(2, taskId);
            b.executeUpdate();
            con.commit();//Here two tables are being updated before the changes are committed to the database. If any of the updates fail, the catch block will roll back the transaction, ensuring that the database remains in a consistent state. 
            //So a task 
        } catch (SQLException e) { con.rollback(); throw e; }
    }
}
public boolean canLecturerReview(int subId, int lecturerId) throws SQLException {
    String sql = """
        SELECT COUNT(*)
        FROM task_submissions s
        JOIN tasks t ON t.id = s.task_id
        JOIN project_groups g ON g.id = t.group_id
        JOIN assignments a ON a.id = g.assignment_id
        JOIN group_members gm ON gm.group_id = t.group_id AND gm.user_id = s.student_id
        WHERE s.id = ? AND a.lecturer_id = ?
          AND gm.member_role = 'leader' AND s.review_status = 'PENDING'
        """;
    try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, subId);
        ps.setInt(2, lecturerId);
        try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1) > 0; }
    }
}

public List<Submission> findLeaderPending(int groupId) throws SQLException {
    String sql = """
        SELECT s.id, s.task_id, t.name AS task_name, s.student_id, u.name AS student_name,
               s.description, s.evidence_link, s.submitted_at
        FROM task_submissions s
        JOIN tasks t ON t.id = s.task_id
        JOIN users u ON u.id = s.student_id
        JOIN group_members gm ON gm.group_id = t.group_id AND gm.user_id = s.student_id
        WHERE t.group_id = ? AND gm.member_role = 'leader' AND s.review_status = 'PENDING'
        ORDER BY s.submitted_at
        """;
    List<Submission> list = new ArrayList<>();
    try (Connection con = DBUtil.get(); PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, groupId);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Submission(rs.getInt("id"), rs.getInt("task_id"), rs.getString("task_name"),
                    rs.getInt("student_id"), rs.getString("student_name"), rs.getString("description"),
                    rs.getString("evidence_link"), rs.getTimestamp("submitted_at")));
            }
        }
    }
    return list;
}
}
