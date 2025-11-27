package com.university.dao;
import com.university.model.User;
import com.university.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UserDAO {
    
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setLoginAttempts(rs.getInt("login_attempts"));
                user.setLocked(rs.getBoolean("locked"));
                
            
                resetLoginAttempts(username);
                return user;
            } else {
            
                incrementLoginAttempts(username);
                return null;
            }
        } catch (SQLException e) {
            System.err.println("登录验证失败: " + e.getMessage());
            return null;
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
    }
    
    private void incrementLoginAttempts(String username) {
        String sql = "UPDATE users SET login_attempts = login_attempts + 1 WHERE username = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.executeUpdate();
            
        
            User user = getUserByUsername(username);
            if (user != null && user.getLoginAttempts() >= 2) { // 已经是第3次失败
                lockUser(username);
            }
        } catch (SQLException e) {
            System.err.println("增加登录失败次数失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    private void resetLoginAttempts(String username) {
        String sql = "UPDATE users SET login_attempts = 0, locked = false WHERE username = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("重置登录失败次数失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    private void lockUser(String username) {
        String sql = "UPDATE users SET locked = true WHERE username = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("锁定用户失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    public User getUserByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setLoginAttempts(rs.getInt("login_attempts"));
                user.setLocked(rs.getBoolean("locked"));
                return user;
            }
        } catch (SQLException e) {
            System.err.println("获取用户信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return null;
    }
    
    public boolean changePassword(String username, String oldPassword, String newPassword) {
    
        if (!validateOldPassword(username, oldPassword)) {
            return false;
        }
        
        String sql = "UPDATE users SET password = ? WHERE username = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, newPassword);
            pstmt.setString(2, username);
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("修改密码失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    private boolean validateOldPassword(String username, String oldPassword) {
        String sql = "SELECT password FROM users WHERE username = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return oldPassword.equals(rs.getString("password"));
            }
        } catch (SQLException e) {
            System.err.println("验证旧密码失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return false;
    }
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users ORDER BY id";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setLoginAttempts(rs.getInt("login_attempts"));
                user.setLocked(rs.getBoolean("locked"));
                users.add(user);
            }
        } catch (SQLException e) {
            System.err.println("获取用户列表失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return users;
    }
}