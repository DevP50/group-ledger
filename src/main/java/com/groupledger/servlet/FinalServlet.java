package com.groupledger.servlet;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import  com.groupledger.dao.FinalDAO;
@WebServlet("/student/final")
public class FinalServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int groupId = Integer.parseInt(req.getParameter("groupId"));
            int userId = (Integer) req.getSession(false).getAttribute("userId");
            String link = req.getParameter("link") == null ? "" : req.getParameter("link").trim();
            String notes = req.getParameter("notes") == null ? "" : req.getParameter("notes").trim();
            String msg = link.isEmpty() ? "Add the link to your compiled document."
                                        : new FinalDAO().submitFinal(groupId, userId, link, notes);
            String back = req.getContextPath() + "/student/group?id=" + groupId;
            resp.sendRedirect(msg == null ? back : back + "&error=" + java.net.URLEncoder.encode(msg, "UTF-8"));
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Could not submit", e);
        }
    }
}