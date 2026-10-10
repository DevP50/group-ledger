package com.groupledger.servlet;

import com.groupledger.dao.SubmissionDAO;
import com.groupledger.dao.TaskDAO;
import com.groupledger.model.Task;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/student/task")
public class TaskServlet extends HttpServlet {
    private final TaskDAO taskDAO = new TaskDAO();//Creating the taskDAO object from the task dao class to interact with the database for task-related operations.
    private final SubmissionDAO subDAO = new SubmissionDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Task task = loadOwnTask(req);//Checks if the user send the request is a logged-in student and has a task assigned to them. 
            // If the task exists and is assigned to the logged-in student, it returns the task object; otherwise, it returns null.
            if (task == null) { resp.sendError(HttpServletResponse.SC_FORBIDDEN); 
                return; 
            }
            req.setAttribute("task", task);
            req.getRequestDispatcher("/WEB-INF/views/student/task.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Could not load task", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Task task = loadOwnTask(req);
            if (task == null) { 
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return; 
            }
            String action = req.getParameter("action");//Action is a parameter that is sent from the client-side (usually from a form submission or an AJAX request) to indicate what specific action the user wants to perform on the task. It could be values like "start", "submit", etc., which determine how the server should process the request.
            String status = task.getStatus();// get the status value of a task
            String error = "";

            if ("start".equals(action) && (status.equals("PENDING") || status.equals("REVISION_REQUIRED"))) {
                taskDAO.updateStatus(task.getId(), "IN_PROGRESS");
            } else if ("submit".equals(action) && status.equals("IN_PROGRESS")) {
                String desc = req.getParameter("description");
                String link = req.getParameter("link");
                if (desc == null || desc.trim().isEmpty()) {
                    error = "&error=1";
                } else {
                    int userId = (Integer) req.getSession(false).getAttribute("userId");
                    subDAO.create(task.getId(), userId, desc.trim(), link == null ? "" : link.trim());
                    taskDAO.updateStatus(task.getId(), "PENDING_LEADER_APPROVAL");
                }
            }
            resp.sendRedirect(req.getContextPath() + "/student/task?id=" + task.getId() + error);
        } catch (SQLException e) {
            throw new ServletException("Could not save", e);
        }
    }

    // Returns the task only if it exists AND is assigned to the logged-in student
    private Task loadOwnTask(HttpServletRequest req) throws SQLException {
        int id;
        try { 
            id = Integer.parseInt(req.getParameter("id")); 
        } catch (NumberFormatException e) { 
            return null; 
        }
        Task t = taskDAO.findById(id);//Finds the task by its ID using the TaskDAO.
        HttpSession s = req.getSession(false);//THis line retrieves the current HTTP session associated with the request. If there is no existing session, it returns null. This is used to check if the user is logged in and to access user-specific data stored in the session.
        Object uid = (s == null) ? null : s.getAttribute("userId");
        if (t == null || uid == null || !String.valueOf(uid).equals(t.getAssignedTo())) return null;
        return t;
    }
}