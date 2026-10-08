package com.groupledger.servlet;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;

@WebServlet({"/admin/home", "/lecturer/home", "/student/home"})
public class HomeServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
       String path = req.getServletPath();//Get the path of the servlet that was called. This is useful for determining which role the user has and which home page to display.
       req.getRequestDispatcher("/WEB-INF/views" + path + ".jsp").forward(req,res);//This line forwards the request to the appropriate JSP file based on the servlet path
    }
    
}
