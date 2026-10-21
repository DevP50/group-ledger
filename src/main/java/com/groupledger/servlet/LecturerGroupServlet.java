
package com.groupledger.servlet;

import com.groupledger.dao.DBUtil;
import com.groupledger.dao.SubmissionDAO;
import com.groupledger.dao.TaskAssignDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/lecturer/group")
public class LecturerGroupServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null ||
                !"lecturer".equals(session.getAttribute("role")) ||
                !(session.getAttribute("userId") instanceof Integer)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        int lecturerId = (Integer) session.getAttribute("userId");
        String groupParam = req.getParameter("id");

        try {
            if (groupParam == null || groupParam.isBlank()) {
                req.setAttribute("groups", findLecturerGroups(lecturerId));

                req.getRequestDispatcher(
                        "/WEB-INF/views/lecturer/groups.jsp"
                ).forward(req, resp);

                return;
            }

            int groupId;

            try {
                groupId = Integer.parseInt(groupParam);
            } catch (NumberFormatException e) {
                resp.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid group ID");
                return;
            }

            Map<String, Object> group =
                    findLecturerGroup(groupId, lecturerId);

            if (group == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Group not found");
                return;
            }

            req.setAttribute("group", group);
            req.setAttribute("members", findMembers(groupId));
            req.setAttribute("tasks", findTasks(groupId));
            req.setAttribute("taskSubmissions",
                    findTaskSubmissions(groupId));
            req.setAttribute("assignmentSubmissions",
                    findAssignmentSubmissions(groupId));
            req.setAttribute("leaderPending", new SubmissionDAO().findLeaderPending(groupId));
            req.setAttribute("assignedPoints", new TaskAssignDAO().assignedPoints(groupId));

            req.getRequestDispatcher(
                    "/WEB-INF/views/lecturer/group.jsp"
            ).forward(req, resp);

        } catch (SQLException e) {
            throw new ServletException(
                    "Could not load lecturer group information", e);
        }
    }

    private List<Map<String, Object>> findLecturerGroups(int lecturerId)
            throws SQLException {

        String sql =
                "SELECT g.id, g.name, g.status, a.title AS assignment_title, " +
                "(SELECT COUNT(*) FROM group_members gm " +
                " WHERE gm.group_id = g.id) AS member_count, " +
                "(SELECT COUNT(*) FROM tasks t " +
                " WHERE t.group_id = g.id) AS task_count " +
                "FROM project_groups g " +
                "JOIN assignments a ON a.id = g.assignment_id " +
                "WHERE a.lecturer_id = ? " +
                "ORDER BY g.name";

        return query(sql, lecturerId);
    }

    private Map<String, Object> findLecturerGroup(
            int groupId, int lecturerId) throws SQLException {

        String sql =
                "SELECT g.id, g.name, g.status, g.feedback, " +
                "a.title AS assignment_title, a.deadline, " +
                "a.status AS assignment_status " +
                "FROM project_groups g " +
                "JOIN assignments a ON a.id = g.assignment_id " +
                "WHERE g.id = ? AND a.lecturer_id = ?";

        List<Map<String, Object>> results =
                query(sql, groupId, lecturerId);

        return results.isEmpty() ? null : results.get(0);
    }

    private List<Map<String, Object>> findMembers(int groupId)
            throws SQLException {

        String sql =
                "SELECT u.id, u.name, u.email, " +
                "gm.member_role " +
                "FROM group_members gm " +
                "JOIN users u ON u.id = gm.user_id " +
                "WHERE gm.group_id = ? " +
                "ORDER BY gm.member_role, u.name";

        return query(sql, groupId);
    }

    private List<Map<String, Object>> findTasks(int groupId)
            throws SQLException {

        String sql =
                "SELECT t.id, t.name, t.description, t.points, " +
                "t.status, t.created_at, " +
                "u.name AS assigned_student " +
                "FROM tasks t " +
                "LEFT JOIN users u ON u.id = t.assigned_to " +
                "WHERE t.group_id = ? " +
                "ORDER BY t.created_at DESC";

        return query(sql, groupId);
    }

    private List<Map<String, Object>> findTaskSubmissions(int groupId)
            throws SQLException {// this function retrieves a list of task submissions for a specific group from the database. It takes the groupId as a parameter and executes a SQL query to fetch the relevant submission data, including submission ID, task ID, student ID, description, evidence link, submission timestamp, review status, feedback, student name, and task name. The results are returned as a list of maps, where each map represents a submission with its associated data.

        String sql =
                "SELECT ts.id, ts.task_id, ts.student_id, " +
                "ts.description, ts.evidence_link, ts.submitted_at, " +
                "ts.review_status, ts.feedback, " +
                "u.name AS student_name, t.name AS task_name " +
                "FROM task_submissions ts " +
                "JOIN tasks t ON t.id = ts.task_id " +
                "JOIN users u ON u.id = ts.student_id " +
                "WHERE t.group_id = ? " +
                "ORDER BY ts.submitted_at DESC";

        return query(sql, groupId);
    }

    private List<Map<String, Object>> findAssignmentSubmissions(
            int groupId) throws SQLException {//loads group assignment submissions for lecturer review.

        String sql =
                "SELECT s.id, s.assignment_id, s.submitted_by, " +
                "s.document_link, s.notes, s.submitted_at, " +
                "s.status, s.feedback, s.reviewed_at, " +
                "u.name AS submitted_by_name " +
                "FROM assignment_submissions s " +
                "JOIN users u ON u.id = s.submitted_by " +
                "WHERE s.group_id = ? " +
                "ORDER BY s.submitted_at DESC";

        return query(sql, groupId);
    }

    private List<Map<String, Object>> query(
            String sql, int... parameters) throws SQLException {

        List<Map<String, Object>> rows = new ArrayList<>();

        try (Connection con = DBUtil.get();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (int i = 0; i < parameters.length; i++) {
                ps.setInt(i + 1, parameters[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {
                int columnCount = rs.getMetaData().getColumnCount();

                while (rs.next()) {
                    Map<String, Object> row = new LinkedHashMap<>();

                    for (int i = 1; i <= columnCount; i++) {
                        row.put(
                                rs.getMetaData().getColumnLabel(i),
                                rs.getObject(i)
                        );
                    }

                    rows.add(row);
                }
            }
        }

        return rows;
    }
}
