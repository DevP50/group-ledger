package com.groupledger.servlet;

import com.groupledger.dao.SetupDAO;
import com.groupledger.service.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/setup")
public class SetupServlet extends HttpServlet {
    private final SetupDAO dao = new SetupDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            if (dao.adminExists()) { 
                resp.sendRedirect(req.getContextPath() + "/login"); 
                return; 
            }
            req.getRequestDispatcher("/WEB-INF/views/setup.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Setup check failed", e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String self = req.getContextPath() + "/setup";
        try {
            if (dao.adminExists()) { 
                resp.sendRedirect(req.getContextPath() + "/login"); 
                return; 
            }
            String name = val(req, "name"), email = val(req, "email").toLowerCase();
            String pw = req.getParameter("password") == null ? "" : req.getParameter("password");
            String msg;
            if (name.isEmpty() || !email.matches(".+@.+\\..+")){ 
                msg = "Enter a name and a valid email.";
            }
            else if (pw.length() < 8) {
                msg = "Use at least 8 characters for the admin password.";

            }
            else msg = dao.createAdmin(name, email, PasswordUtil.hash(pw));
            if (msg == null) resp.sendRedirect(req.getContextPath() + "/login");
            else resp.sendRedirect(self + "?error=" + java.net.URLEncoder.encode(msg, "UTF-8"));
        } catch (SQLException e) { throw new ServletException("Setup failed", e); }
    }

    private String val(HttpServletRequest req, String k) {
        String v = req.getParameter(k);
        return v == null ? "" : v.trim();
    }
}