package com.groupledger.servlet;

import com.groupledger.dao.UserDAO;
import com.groupledger.model.User;
import com.groupledger.service.PasswordUtil;
import java.io.IOException;
import java.sql.SQLException;
import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.groupledger.dao.AdminDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UserDAO  userDao = new UserDAO();

    @Override 
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req,res);
    }//Get the login data and forward it to the login page 

    @Override 
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException,IOException{//throws ServletException, IOException is used for error handling. It indicates that the method may throw these exceptions, and the caller should handle them appropriately.
        // Handle POST request for login
        String email = req.getParameter("email");//Get the email parameter from the request object. This is typically sent from a form submission in the login page.
        String password = req.getParameter("password");//Get the password parameter from the request object. This is typically sent from a form submission in the login page.
        try {
            User user = userDao.findByEmail(email);//Finding the user by email using the UserDAO. This method queries the database to retrieve the user record associated with the provided email.
            if (user != null && password != null && PasswordUtil.verify(password, user.getpasswordHash())){//verifies compars the provided password with the stored password hash using the PasswordUtil class. This is a security measure to ensure that the password is correct without storing it in plain text.
             try{
                if(!new AdminDAO().isActive(user.getId())){//Checks if the user account is active by calling the isActive method of the AdminDAO. If the account is not active, it sets an error message and forwards the request back to the login page.
                    req.setAttribute("error", "This account has been deactivated. Please contact your administrator.");
                    req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req,res);
                    return;
                }
             }catch(SQLException exception){
                 throw new ServletException("This account has been deactivated. Please contact your administrator.",exception);
                }
                
                HttpSession session = req.getSession();//Creates a new session or retrieves the existing session associated with the request. This is used to store user-specific data across multiple requests.
                req.changeSessionId();
                session.setAttribute("userId", user.getId());
                session.setAttribute("userName", user.getName());
                session.setAttribute("role", user.getRole());
                res.sendRedirect(req.getContextPath() + "/"+ user.getRole() + "/home");//Redirects the user to the dashboard page after successful login. The context path is prepended to ensure the correct URL is used.
            
            }else{
                req.setAttribute("error", "Invalid email or password");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req,res);
            }
        
        }catch (SQLException e) {
            throw new ServletException("Database error occurred", e);
        }
    }
}

