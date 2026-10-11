package com.groupledger.servlet;

import com.groupledger.dao.SubmissionDAO;
import com.groupledger.dao.TaskDAO;
import com.groupledger.model.Submission;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student/review")
public class ReviewServlet extends HttpServlet {
    private final SubmissionDAO subDAO = new SubmissionDAO();
    private final TaskDAO taskDAO = new TaskDAO();

    private int subId(HttpServletRequest req) {
        try {
             return Integer.parseInt(req.getParameter("id")); //gets the submission id from the request parameter and parses it as an integer. If the parameter is not present or cannot be parsed as an integer, it will throw a NumberFormatException.
            } catch (Exception e) { 
                return -1; 
            }
    }
    private int userId(HttpServletRequest req) {
        return (Integer) req.getSession(false).getAttribute("userId");//gets the user_id from the session attribute. It retrieves the user_id of the currently logged-in user from the session and returns it as an integer.
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = subId(req);
            if (id < 0 || !subDAO.canReview(id, userId(req))) { 
                resp.sendError(403); 
                return; 
            }
            req.setAttribute("sub", subDAO.findById(id));
            req.getRequestDispatcher("/WEB-INF/views/student/review.jsp").forward(req, resp);
        } catch (SQLException e) { 
            throw new ServletException("Could not load review", e); 
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = subId(req);
            if (id < 0 || !subDAO.canReview(id, userId(req))) { 
                resp.sendError(403); 
                return; 
            }
            Submission s = subDAO.findById(id);
            boolean approve = "approve".equals(req.getParameter("action"));
            String fb = req.getParameter("feedback") == null ? "" : req.getParameter("feedback").trim();
            if (!approve && fb.isEmpty()) {
                resp.sendRedirect(req.getContextPath() + "/student/review?id=" + id + "&error=1");
                return;
            }
            subDAO.decide(id, s.getTaskId(), approve, userId(req), fb);
            int groupId = taskDAO.findById(s.getTaskId()).getGroupId();
            resp.sendRedirect(req.getContextPath() + "/student/group?id=" + groupId);
        } catch (SQLException e) { 
            throw new ServletException("Could not save review", e); 
        }
    }
}