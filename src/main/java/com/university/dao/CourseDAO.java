package com.university.dao;
import com.university.model.Course;
import com.university.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class CourseDAO {
    
    public boolean addCourse(Course course) {
        String sql = "INSERT INTO courses (title, university, teacher, student_count, rating, url, category, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, course.getTitle());
            pstmt.setString(2, course.getUniversity());
            pstmt.setString(3, course.getTeacher());
            pstmt.setString(4, course.getStudentCount());
            pstmt.setString(5, course.getRating());
            pstmt.setString(6, course.getUrl());
            pstmt.setString(7, course.getCategory());
            pstmt.setString(8, course.getDescription());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.err.println("添加课程信息失败: " + e.getMessage());
            return false;
        } finally {
            DatabaseUtil.close(conn, pstmt);
        }
    }
    
    public int[] batchAddCourses(List<Course> courses) {
        String sql = "INSERT INTO courses (title, university, teacher, student_count, rating, url, category, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            conn.setAutoCommit(false);
            pstmt = conn.prepareStatement(sql);
            
            for (Course course : courses) {
                pstmt.setString(1, course.getTitle());
                pstmt.setString(2, course.getUniversity());
                pstmt.setString(3, course.getTeacher());
                pstmt.setString(4, course.getStudentCount());
                pstmt.setString(5, course.getRating());
                pstmt.setString(6, course.getUrl());
                pstmt.setString(7, course.getCategory());
                pstmt.setString(8, course.getDescription());
                pstmt.addBatch();
            }
            
            int[] results = pstmt.executeBatch();
            conn.commit();
            return results;
        } catch (SQLException e) {
            System.err.println("批量添加课程信息失败: " + e.getMessage());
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
    
    public boolean existsByTitle(String title) {
        String sql = "SELECT COUNT(*) FROM courses WHERE title = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, title);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("检查课程标题是否存在失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return false;
    }
    
    public List<Course> findByTitle(String title) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE title LIKE ? ORDER BY title";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + title + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("按课程名称查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return courses;
    }
    
    public List<Course> findByUniversity(String university) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE university LIKE ? ORDER BY title";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + university + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("按学校查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return courses;
    }
    
    public List<Course> findByCategory(String category) {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses WHERE category LIKE ? ORDER BY title";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, "%" + category + "%");
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("按分类查询失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, pstmt, rs);
        }
        return courses;
    }
    
    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        String sql = "SELECT * FROM courses ORDER BY title";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                courses.add(mapResultSetToCourse(rs));
            }
        } catch (SQLException e) {
            System.err.println("获取所有课程信息失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return courses;
    }
    
    public List<Object[]> countByUniversity() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT university, COUNT(*) as count FROM courses GROUP BY university ORDER BY count DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] row = new Object[2];
                row[0] = rs.getString("university");
                row[1] = rs.getInt("count");
                results.add(row);
            }
        } catch (SQLException e) {
            System.err.println("统计各学校课程数量失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return results;
    }
    
    public List<Object[]> countByCategory() {
        List<Object[]> results = new ArrayList<>();
        String sql = "SELECT category, COUNT(*) as count FROM courses GROUP BY category ORDER BY count DESC";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Object[] row = new Object[2];
                row[0] = rs.getString("category");
                row[1] = rs.getInt("count");
                results.add(row);
            }
        } catch (SQLException e) {
            System.err.println("统计各分类课程数量失败: " + e.getMessage());
        } finally {
            DatabaseUtil.close(conn, stmt, rs);
        }
        return results;
    }
    
    private Course mapResultSetToCourse(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setId(rs.getInt("id"));
        course.setTitle(rs.getString("title"));
        course.setUniversity(rs.getString("university"));
        course.setTeacher(rs.getString("teacher"));
        course.setStudentCount(rs.getString("student_count"));
        course.setRating(rs.getString("rating"));
        course.setUrl(rs.getString("url"));
        course.setCategory(rs.getString("category"));
        course.setDescription(rs.getString("description"));
        return course;
    }
}