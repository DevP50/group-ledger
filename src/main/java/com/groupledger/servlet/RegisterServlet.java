package com.groupledger.servlet;

import com.groupledger.dao.RegisterDAO;
import com.groupledger.service.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final RegisterDAO dao = new RegisterDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("classes", dao.classOptions());
            req.getRequestDispatcher("/WEB-INF/views/register.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Could not load form", e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String self = req.getContextPath() + "/register";
        try {
            String name = val(req, "name");
            String email = val(req, "email").toLowerCase();
            String pw = req.getParameter("password") == null ? "" : req.getParameter("password");
            String confirm = req.getParameter("confirm") == null ? "" : req.getParameter("confirm");
            String msg;

            if (name.isEmpty() || !email.matches(".+@.+\\..+")) msg = "Enter your name and a valid email.";
            else if (pw.length() < 6) msg = "Password must be at least 6 characters.";
            else if (!pw.equals(confirm)) msg = "Passwords do not match.";
            else {
                int classId = Integer.parseInt(val(req, "classId"));
                msg = dao.registerStudent(name, email, PasswordUtil.hash(pw), classId);
            }
            if (msg == null) resp.sendRedirect(req.getContextPath() + "/login?registered=1");
            else resp.sendRedirect(self + "?error=" + java.net.URLEncoder.encode(msg, "UTF-8"));
        } catch (NumberFormatException e) {
            resp.sendRedirect(self + "?error=Choose+a+class.");
        } catch (SQLException e) { throw new ServletException("Could not register", e); }
    }

    private String val(HttpServletRequest req, String k) {
        String v = req.getParameter(k);
        return v == null ? "" : v.trim();
    }
}