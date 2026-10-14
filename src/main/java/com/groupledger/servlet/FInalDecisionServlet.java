package com.groupledger.servlet;

import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import  com.groupledger.dao.FinalDAO;



@WebServlet("/lecturer/final-decision")
public class FInalDecisionServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int groupId = Integer.parseInt(req.getParameter("groupId"));
            int userId = (Integer) req.getSession(false).getAttribute("userId");
            boolean approve = "approve".equals(req.getParameter("action"));
            String fb = req.getParameter("feedback") == null ? "" : req.getParameter("feedback").trim();
            String back = req.getContextPath() + "/lecturer/group?id=" + groupId;
            if (!approve && fb.isEmpty()) { resp.sendRedirect(back + "&error=1"); return; }
            String msg = new FinalDAO().decide(groupId, userId, approve, fb);
            resp.sendRedirect(msg == null ? back : back + "&error=2");
        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Could not save decision", e);
        }
    }
}