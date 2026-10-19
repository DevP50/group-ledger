package com.groupledger.filter;

import java.io.IOException;

import com.groupledger.dao.AdminDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.FilterChain;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.Filter;


@WebFilter("/*")//This means that we apply tis filter to all the servlets
public class AuthFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException{
        HttpServletResponse httpResponse = (HttpServletResponse) res;
        httpResponse.setHeader("Cache-Control", "no-store, no-cache, must-revalidate, max-age=0");
        httpResponse.setHeader("Pragma", "no-cache");
        httpResponse.setDateHeader("Expires", 0);
        HttpServletRequest httpRequest = (HttpServletRequest) req;
        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        if (path.isEmpty() || path.equals("/") || path.equals("/login")
                || path.equals("/logout") || path.equals("/hello")
                || path.startsWith("/css/") || path.startsWith("/js/") || path.startsWith("/register") || path.startsWith("/setup")) {
            chain.doFilter(httpRequest, res);//If any of those paths are put on the browser they are allowed access
            return;
        }
        HttpSession session = httpRequest.getSession(false);
        String role = (session == null) ? null : (String) session.getAttribute("role");
        if(role == null){
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
            return;
        }
        Object uid = session.getAttribute("userId");
        try {
          if (uid != null && !new AdminDAO().isActive((Integer) uid)) {//If the user id is not null
            //i.e they have already logged in before and has an account and 
          session.invalidate();
          httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
          return;
         }
        } catch (java.sql.SQLException e) {
             throw new ServletException(e);
        }
        boolean forbidden = (path.startsWith("/admin/") && !role.equals("admin")) || (path.startsWith("/lecturer/") && !role.equals("lecturer")) || (path.startsWith("/student/") && !role.equals("student"));

        if (forbidden){
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "You do not have permission to access this resource.");
            return;
        }
        chain.doFilter(httpRequest, res);
    }
    
}
