package com.university.dao;
import com.university.model.University;
import com.university.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UniversityDAO {
    
    public boolean addUniversity(University university) {
        String sql = "INSERT INTO universities (name, code, department, location, level, remark) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, university.getName());
            pstmt.setString(2, university.getCode());
            pstmt.setString(3, university.getDepartment());
            pstmt.setString(4, university.getLocation());
            pstmt.setString(5, university.getLevel());
            pstmt.setString(6, university.getRemark());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("添加大学信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    public int[] batchAddUniversities(List<University> universities) {
        String sql = "INSERT INTO universities (name, code, department, location, level, remark) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            conn.setAutoCommit(false);
            pstmt = conn.prepareStatement(sql);
            
            for (University university : universities) {
                pstmt.setString(1, university.getName());
                pstmt.setString(2, university.getCode());
                pstmt.setString(3, university.getDepartment());
                pstmt.setString(4, university.getLocation());
                pstmt.setString(5, university.getLevel());
                pstmt.setString(6, university.getRemark());
                pstmt.addBatch();
            }
            
            int[] results = pstmt.executeBatch();
            conn.commit();
            return results;
        } catch (SQLException e) {
            System.err.println("批量添加大学信息失败: " + e.getMessage());
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                System.err.println("回滚失败: " + ex.getMessage());
            }
            return new int[0];
        } finally {
            try {
                if (conn != null) {
                    conn.setAutoCommit(true);
                }
            } catch (SQLException e) {
                System.err.println("恢复自动提交失败: " + e.getMessage());
            }
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    public boolean existsByName(String name) {
        String sql = "SELECT COUNT(*) FROM universities WHERE name = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("检查大学名称是否存在失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return false;
    }
    
    public boolean existsByCode(String code) {
        String sql = "SELECT COUNT(*) FROM universities WHERE code = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, code);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("检查学校标识码是否存在失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return false;
    }
    
    public List<University> findByName(String name) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE name LIKE ? ORDER BY name";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + name + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            System.err.println("按名称查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return universities;
    }
    
    public List<University> findByLocation(String location) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE location = ? ORDER BY name";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, location);
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            System.err.println("按地区查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return universities;
    }
    
    public List<University> findByLevel(String level) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE level LIKE ? ORDER BY name";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + level + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            System.err.println("按办学层次查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return universities;
    }
    
    public List<University> findByDepartment(String department) {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities WHERE department LIKE ? ORDER BY name";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + department + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            System.err.println("按主管部门查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return universities;
    }
    
    public List<University> getAllUniversities() {
        List<University> universities = new ArrayList<>();
        String sql = "SELECT * FROM universities ORDER BY name";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                universities.add(mapResultSetToUniversity(rs));
            }
        } catch (SQLException e) {
            System.err.println("获取所有大学信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return universities;
    }
    
    public List<Object[]> countByLocation() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT location, COUNT(*) as count FROM universities GROUP BY location ORDER BY count DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] row = new Object[2];
                row[0] = rs.getString("location");
                row[1] = rs.getInt("count");
                results.add(row);
            }
        } catch (SQLException e) {
            System.err.println("统计各地区大学数量失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return results;
    }
    
    public List<Object[]> countByLevel() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT level, COUNT(*) as count FROM universities GROUP BY level ORDER BY count DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] row = new Object[2];
                row[0] = rs.getString("level");
                row[1] = rs.getInt("count");
                results.add(row);
            }
        } catch (SQLException e) {
            System.err.println("统计各办学层次大学数量失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return results;
    }
    
    public List<Object[]> countByDepartment() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT department, COUNT(*) as count FROM universities GROUP BY department ORDER BY count DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] row = new Object[2];
                row[0] = rs.getString("department");
                row[1] = rs.getInt("count");
                results.add(row);
            }
        } catch (SQLException e) {
            System.err.println("统计各主管部门大学数量失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return results;
    }
    
    private University mapResultSetToUniversity(ResultSet rs) throws SQLException {
        University university = new University();
        university.setId(rs.getInt("id"));
        university.setName(rs.getString("name"));
        university.setCode(rs.getString("code"));
        university.setDepartment(rs.getString("department"));
        university.setLocation(rs.getString("location"));
        university.setLevel(rs.getString("level"));
        university.setRemark(rs.getString("remark"));
        return university;
    }
}