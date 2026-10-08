package com.groupledger.servlet;

import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/logout")

public class LogoutServlet extends HttpServlet {
    @Override 
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException{
        HttpSession session = req.getSession(false);//This line checks whether the user in the system has a session
        if (session != null){
            session.invalidate();//The .invalidate() actually invalidates the session or logs out the user

        }
        res.sendRedirect(req.getContextPath() + "/login");//if the session is null then how are you even here? This line redirects the user to the login page after logging out. It ensures that the user is taken back to the login page after their session has been invalidated.
    }
}
