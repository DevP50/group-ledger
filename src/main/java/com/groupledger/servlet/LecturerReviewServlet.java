package com.groupledger.servlet;

import com.groupledger.dao.SubmissionDAO;
import com.groupledger.dao.TaskDAO;
import com.groupledger.model.Submission;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/lecturer/review")
public class LecturerReviewServlet extends HttpServlet {
    private final SubmissionDAO subDAO = new SubmissionDAO();
    private final TaskDAO taskDAO = new TaskDAO();

    private int subId(HttpServletRequest req) {
        try { return Integer.parseInt(req.getParameter("id")); } catch (Exception e) { return -1; }
    }
    private int userId(HttpServletRequest req) {
        return (Integer) req.getSession(false).getAttribute("userId");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = subId(req);
            if (id < 0 || !subDAO.canLecturerReview(id, userId(req))) { resp.sendError(403); return; }
            Submission submission = subDAO.findById(id);
            if (submission == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
            var task = taskDAO.findById(submission.getTaskId());
            if (task == null) { resp.sendError(HttpServletResponse.SC_NOT_FOUND); return; }
            req.setAttribute("sub", submission);
            req.setAttribute("groupId", task.getGroupId());
            req.setAttribute("lecturerReview", true);
            req.getRequestDispatcher("/WEB-INF/views/student/review.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Could not load review", e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = subId(req);
            if (id < 0 || !subDAO.canLecturerReview(id, userId(req))) { resp.sendError(403); return; }
            Submission s = subDAO.findById(id);
            boolean approve = "approve".equals(req.getParameter("action"));
            String fb = req.getParameter("feedback") == null ? "" : req.getParameter("feedback").trim();
            if (!approve && fb.isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/lecturer/review?id=" + id + "&error=1");
                return;
            }
            subDAO.decide(id, s.getTaskId(), approve, userId(req), fb);
            int groupId = taskDAO.findById(s.getTaskId()).getGroupId();
            resp.sendRedirect(req.getContextPath() + "/lecturer/group?id=" + groupId);
        } catch (SQLException e) { throw new ServletException("Could not save review", e); }
    }
}