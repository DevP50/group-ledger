package com.groupledger.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String URL ="jdbc:mysql://localhost:3306/groupledger";
    private static final  String User = "root";//what does root mean?
    private static final String PASSWORD = "";
    
    static{//Static Initializer block that calls the Class.forName() method to load the JDBC driver class by name. This is necessary to establish a connection to the database. 
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");//Looks for the class with the name that
        }
        catch (ClassNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, User, PASSWORD);
    }
}
