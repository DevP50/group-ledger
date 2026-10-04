package com.groupledger.servlet;

import com.groupledger.dao.DBUtil;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/dbhello")
public class DbHelloServlet extends HttpServlet {
    @Override 
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
              throws ServletException, IOException {
            int count = 0;
            try (Connection con = DBUtil.get();
                PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM users");//The PreparedStatement is an interface that allows you to run pre-compiled sql statement safely
                ResultSet rs = ps.executeQuery()){//Cursor that allows you to iterate over the results of a query
                 if (rs.next()){
                  count = rs.getInt(1);
               }
                }catch (SQLException e){
                    throw new ServletException(e);
                }
                req.setAttribute("count", count);
                req.getRequestDispatcher("/WEB-INF/views/dbhello.jsp").forward(req, resp);//This line tells servlet where to serve the response to
              }
}
