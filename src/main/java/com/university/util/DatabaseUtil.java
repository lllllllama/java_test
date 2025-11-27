package com.university.util;

import java.io.*;
import java.sql.*;
import java.util.Properties;

public class DatabaseUtil {
    private static Properties props = new Properties();
    
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            // 加载配置文件
            loadConfig();
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL驱动加载失败: " + e.getMessage());
        }
    }
    
    private static void loadConfig() {
        try (InputStream input = DatabaseUtil.class.getClass().getResourceAsStream("/database.properties")) {
            if (input != null) {
                props.load(input);
            }
        } catch (IOException e) {
            System.err.println("加载配置文件失败: " + e.getMessage());
            // 使用默认配置
            setDefaultConfig();
        }
    }
    
    private static void setDefaultConfig() {
        props.setProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        props.setProperty("db.url", "jdbc:mysql://localhost:3306/university_management?useUnicode=true&characterEncoding=UTF-8&useSSL=false&serverTimezone=UTC");
        props.setProperty("db.username", "root");
        props.setProperty("db.password", "password");
    }
    
    public static Connection getConnection() throws SQLException {
        String url = props.getProperty("db.url");
        String username = props.getProperty("db.username");
        String password = props.getProperty("db.password");
        
        return DriverManager.getConnection(url, username, password);
    }
    
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                System.err.println("关闭ResultSet失败: " + e.getMessage());
            }
        }
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                System.err.println("关闭Statement失败: " + e.getMessage());
            }
        }
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("关闭Connection失败: " + e.getMessage());
            }
        }
    }
    
    public static void close(Connection conn, Statement stmt) {
        close(conn, stmt, null);
    }
    
    public static boolean testConnection() {
        Connection conn = null;
        try {
            conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println("数据库连接测试失败: " + e.getMessage());
            return false;
        } finally {
            close(conn, null);
        }
    }
}