package com.groupledger.servlet;

import com.groupledger.dao.AdminDAO;
import com.groupledger.service.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/users")
public class AdminServlet extends HttpServlet {
    private final AdminDAO dao = new AdminDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            HttpSession s = req.getSession(false);
            Object flash = s.getAttribute("flash");
            if (flash != null) { req.setAttribute("flash", flash); s.removeAttribute("flash"); }
            req.setAttribute("institutions", dao.institutions());
            req.setAttribute("classes", dao.classOptions());
            req.setAttribute("users", dao.users());
            req.getRequestDispatcher("/WEB-INF/views/admin/users.jsp").forward(req, resp);
        } catch (SQLException e) { throw new ServletException("Could not load admin page", e); }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession s = req.getSession(false);
        int adminId = (Integer) s.getAttribute("userId");
        String action = val(req, "action");
        String msg = null;
        try {
            if (action.equals("addInstitution")) {
                msg = dao.addInstitution(val(req, "name"));
            } else if (action.equals("addClass")) {
                msg = dao.addClass(Integer.parseInt(val(req, "institution")), val(req, "name"));
            } else if (action.equals("createLecturer")) {
                String name = val(req, "name"), email = val(req, "email").toLowerCase(), pw = val(req, "password");
                if (name.isEmpty() || !email.matches(".+@.+\\..+")) msg = "Enter a name and a valid email.";
                else if (pw.length() < 6) msg = "The temporary password needs at least 6 characters.";
                else {
                    msg = dao.createLecturer(name, email, PasswordUtil.hash(pw), Integer.parseInt(val(req, "institution")));
                    if (msg == null) msg = "Lecturer created. Email: " + email + " | Temporary password: " + pw;
                }
            } else if (action.equals("deactivate")) {
                msg = dao.setActive(Integer.parseInt(val(req, "id")), false, adminId);
            } else if (action.equals("activate")) {
                msg = dao.setActive(Integer.parseInt(val(req, "id")), true, adminId);
            } else if (action.equals("delete")) {
                msg = dao.deleteUser(Integer.parseInt(val(req, "id")), adminId);
            }
            if (msg != null) s.setAttribute("flash", msg);
        } catch (NumberFormatException e) {
            s.setAttribute("flash", "Invalid request.");
        } catch (SQLException e) { throw new ServletException("Admin action failed", e); }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private String val(HttpServletRequest req, String k) {
        String v = req.getParameter(k);
        return v == null ? "" : v.trim();
    }
}