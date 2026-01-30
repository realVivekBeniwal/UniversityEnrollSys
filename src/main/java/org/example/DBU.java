package org.example;

import java.sql.*;

public class DBU {

    public static Connection getConnection() throws Exception{
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/university","root","Vivek@2005");
    }
}

