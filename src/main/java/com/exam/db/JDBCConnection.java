package com.exam.db;
import java.sql.*;

public class JDBCConnection {
    private static Connection conn;
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                String url = "jdbc:mysql://localhost:3306/online_exam_system";
                String user = "root";
                String pass = ""; // CHANGE THIS
                conn = DriverManager.getConnection(url, user, pass);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return conn;
    }
}