package com.groupledger.servlet;

import com.groupledger.dao.AssignmentDAO;
import com.groupledger.dao.GroupSetupDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

@WebServlet("/lecturer/new-group")
public class NewGroupServlet extends HttpServlet {
    private final GroupSetupDAO dao = new GroupSetupDAO();

    private int lecturerId(HttpServletRequest req) {
        return (Integer) req.getSession(false).getAttribute("userId");//Get the lecturer's ID from the session
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            String a = req.getParameter("assignmentId");
            if (a == null) {
                // Step 1: choose which assignment the group is for
                req.setAttribute("assignments", new AssignmentDAO().list(lecturerId(req)));
            } else {
                int assignmentId = Integer.parseInt(a);
                int classId = dao.classOf(assignmentId, lecturerId(req));
                if (classId < 0) { resp.sendError(403); return; }
                // Step 2: the class's free students
                req.setAttribute("assignmentId", assignmentId);
                req.setAttribute("students", dao.freeStudents(assignmentId, classId));
            }
            req.getRequestDispatcher("/WEB-INF/views/lecturer/new-group.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            resp.sendError(400);
        } catch (SQLException e) { throw new ServletException("Could not load form", e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int assignmentId = Integer.parseInt(req.getParameter("assignmentId"));
            int classId = dao.classOf(assignmentId, lecturerId(req));
            if (classId < 0) { 
                resp.sendError(403); 
                return; 
            }

            String self = req.getContextPath() + "/lecturer/new-group?assignmentId=" + assignmentId;
            String name = req.getParameter("name") == null ? "" : req.getParameter("name").trim();
            String[] picked = req.getParameterValues("member");
            String leader = req.getParameter("leader");

            if (name.isEmpty() || picked == null || picked.length < 2 || leader == null) {
                resp.sendRedirect(self + "&error=" + java.net.URLEncoder.encode(
                        "Add a name, at least 2 students and a leader.", "UTF-8"));
                return;
            }
            Set<String> free = new HashSet<>();
            for (String[] s : dao.freeStudents(assignmentId, classId)) free.add(s[0]);

            List<Integer> ids = new ArrayList<>();
            for (String p : picked) {
                if (!free.contains(p)) {
                    resp.sendRedirect(self + "&error=" + java.net.URLEncoder.encode(
                            "A selected student is not available for this assignment.", "UTF-8"));
                    return;
                }
                ids.add(Integer.parseInt(p));
            }
            if (!Arrays.asList(picked).contains(leader)) {
                resp.sendRedirect(self + "&error=" + java.net.URLEncoder.encode(
                        "The leader must be one of the ticked students.", "UTF-8"));
                return;
            }
            int groupId = dao.createGroup(assignmentId, name, Integer.parseInt(leader), ids);
            resp.sendRedirect(req.getContextPath() + "/lecturer/group?id=" + groupId);
        } catch (NumberFormatException e) {
            resp.sendError(400);
        } catch (SQLException e) { 
            throw new ServletException("Could not create group", e); 
        }
    }
}