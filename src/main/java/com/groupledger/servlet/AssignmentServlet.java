package com.groupledger.servlet;

import com.groupledger.dao.AssignmentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/lecturer/assignments")
public class AssignmentServlet extends HttpServlet {
    private final AssignmentDAO dao = new AssignmentDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession s = req.getSession(false);
            int lecturerId = (Integer) s.getAttribute("userId");
            Object flash = s.getAttribute("flash");
            if (flash != null) { req.setAttribute("flash", flash); s.removeAttribute("flash"); }
            req.setAttribute("classes", dao.classesFor(lecturerId));
            req.setAttribute("assignments", dao.list(lecturerId));
            req.setAttribute("groupRows", dao.groupsOf(lecturerId));
            req.getRequestDispatcher("/WEB-INF/views/lecturer/assignments.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Could not load assignments", e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        try {
            int lecturerId = (Integer) s.getAttribute("userId");
            String msg = dao.create(lecturerId,
                    Integer.parseInt(val(req, "classId")),
                    val(req, "title"), val(req, "description"), val(req, "deadline"));
            s.setAttribute("flash", msg == null ? "Assignment created." : msg);
        } catch (NumberFormatException e) {
            s.setAttribute("flash", "Choose a class.");
        } catch (SQLException e) { throw new ServletException("Could not create assignment", e); }
        resp.sendRedirect(req.getContextPath() + "/lecturer/assignments");
    }

    private String val(HttpServletRequest req, String k) {
        String v = req.getParameter(k);
        return v == null ? "" : v.trim();
    }
}