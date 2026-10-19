package com.groupledger.servlet;

import com.groupledger.dao.DashboardDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/student/dashboard")
public class StudentDashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int userId = (Integer) req.getSession(false).getAttribute("userId");
            DashboardDAO dao = new DashboardDAO();
            req.setAttribute("profile", dao.profile(userId));
            req.setAttribute("myGroups", dao.groups(userId));
            req.setAttribute("myTasks", dao.tasks(userId));
            req.setAttribute("pendingReviews", dao.pendingReviews(userId));
            req.getRequestDispatcher("/WEB-INF/views/student/dashboard.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Could not load dashboard", e); }
    }
}