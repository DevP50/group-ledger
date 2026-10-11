package com.groupledger.servlet;

import com.groupledger.dao.GroupDAO;
import com.groupledger.dao.SubmissionDAO;
import com.groupledger.dao.TaskDAO;
import com.groupledger.model.GroupInfo;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student/group")
public class GroupServlet extends HttpServlet{
    private final GroupDAO groupDAO = new GroupDAO();
    private final TaskDAO taskDAO = new TaskDAO(); //Creating an instance of the TaskDAO class to interact with the database for task-related operations.

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            GroupInfo group = membership(req);//
            if (group == null) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            show(req, resp, group, null);
        } catch (SQLException e) {
            throw new ServletException("Could not load group", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            GroupInfo group = membership(req);//This line calls the membership method to check if the user is a member of the group. It retrieves the group information based on the group ID and user ID from the request parameters and session attributes.
            // leader-only rule, checked on the server
            if (group == null || !"leader".equals(group.getMemberRole())) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            String name = req.getParameter("name");
            String points = req.getParameter("points");
            String description = req.getParameter("description");
            String assignedTo = req.getParameter("assignedTo");
            String status = req.getParameter("status");
            if (name == null || name.isBlank() || points == null || points.isBlank() || description == null || description.isBlank() || assignedTo == null || assignedTo.isBlank() || status == null || status.isBlank()) {
                show(req, resp, group,
                     "Enter a name, points, description, assigned user and status");
                return;
            }
                taskDAO.create(group.getId(), name.trim(), description, assignedTo,
                    Integer.parseInt(points.trim()), status);
            resp.sendRedirect(req.getContextPath() + "/student/group?id=" + group.getId());
        } catch (SQLException e) {
            throw new ServletException("Could not save task", e);
        }
    }

    private GroupInfo membership(HttpServletRequest req) throws SQLException {
        int groupId = toInt(req.getParameter("id"));
        int userId = (Integer) req.getSession().getAttribute("userId");
        return groupDAO.findMembership(groupId, userId);
    }

    private void show(HttpServletRequest req, HttpServletResponse resp, GroupInfo group, String error)
            throws ServletException, IOException, SQLException {
            if("leader".equals(group.getMemberRole())){
               int userId = (Integer) req.getSession(false).getAttribute("userId");//We pass the userId to the findPendingByGroup method to retrieve any pending submissions for the group that are assigned to the logged-in leader. This allows the leader to view and manage pending submissions for their group.
               req.setAttribute("pending", new SubmissionDAO().findPendingByGroup(group.getId(), userId));
            }
        req.setAttribute("group", group);
        req.setAttribute("tasks", taskDAO.getTasksByGroupId(group.getId()));
        req.setAttribute("error", error);
        req.getRequestDispatcher("/WEB-INF/views/student/group.jsp").forward(req, resp);
    }

    private int toInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return -1;
        }
    }
}

