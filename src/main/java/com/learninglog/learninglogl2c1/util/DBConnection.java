package com.learninglog.learninglogl2c1.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    final static String DB_NAME="learning_log";
    final static String DB_URL="jdbc:mysql://localhost:3306/"+DB_NAME;
    final static String USERNAME="root";
    final static String PASSWORD="password";

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        return DriverManager.getConnection(DB_URL,USERNAME,PASSWORD);
    }
}

