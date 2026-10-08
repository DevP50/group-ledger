package com.groupledger.servlet;

import com.groupledger.dao.GroupDAO;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student/groups")
public class StudentGroupsServlet extends HttpServlet {
    private final GroupDAO groupDAO = new GroupDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            int userId = (Integer) req.getSession().getAttribute("userId");
            req.setAttribute("groups", groupDAO.findMemberships(userId));
            req.getRequestDispatcher("/WEB-INF/views/student/groups.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Could not load student groups", e);
        }
    }
}
