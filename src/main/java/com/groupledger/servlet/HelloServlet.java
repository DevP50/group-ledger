package com.groupledger.servlet;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    @Override //This is used to add new functionality 
    //ontop the existing one in HttpServlet class
    protected void doGet(HttpServletRequest req, HttpServletResponse res)//doGet is used to handle GET requests 
       throws ServletException, IOException {
       res.setContentType("text/plain");//Also set the contentType before writing the output
       res.getWriter().print("GroupLedger is alive");
       }
}