package com.groupledger.servlet;

import com.groupledger.dao.TaskAssignDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/student/assign-task")
public class AssignTaskServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int groupId = Integer.parseInt(req.getParameter("groupId"));
            int userId = (Integer) req.getSession(false).getAttribute("userId");
            String name = req.getParameter("name");
            int memberId = Integer.parseInt(req.getParameter("memberId"));
            int points = Integer.parseInt(req.getParameter("points"));
            String msg = new TaskAssignDAO().addTask(groupId, userId, name, memberId, points);
            String back = req.getContextPath() + "/student/group?id=" + groupId;
            resp.sendRedirect(msg == null ? back : back + "&error=" + java.net.URLEncoder.encode(msg, "UTF-8"));
        } catch (NumberFormatException e) {
            resp.sendError(400);
        } catch (SQLException e) { throw new ServletException("Could not assign task", e); }
    }
}