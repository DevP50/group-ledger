package com.groupledger.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override 
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
        HttpSession session = req.getSession(false);//will return the current session if it exists, or null if there is no current session. This is useful for checking if a user is logged in without creating a new session.
        if (session == null || session.getAttribute("role") == null){
            res.sendRedirect(req.getContextPath() + "/login");//if there user doesn't have a session or a role in the databse redirect them to the login page.This prevents people from directly accessing the dashboard without logging in.
            return;
        }else{
            req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req,res);//if the user has a session and a role in the database forward them to the dashboard page
        }
    }
}
