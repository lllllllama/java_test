package com.university.service;
import com.university.dao.CourseDAO;
import com.university.model.Course;
import java.util.List;
import java.util.Scanner;
public class CourseQueryService {
    private CourseDAO courseDAO;
    private Scanner scanner;
    
    public CourseQueryService() {
        this.courseDAO = new CourseDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public void showCourseQueryMenu() {
        while (true) {
            System.out.println("\n=== 课程查询模块 ===");
            System.out.println("1. 按课程名称查询");
            System.out.println("2. 按开课学校查询");
            System.out.println("3. 按课程分类查询");
            System.out.println("4. 查看所有课程信息");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择查询方式：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        queryByTitle();
                        break;
                    case 2:
                        queryByUniversity();
                        break;
                    case 3:
                        queryByCategory();
                        break;
                    case 4:
                        queryAll();
                        break;
                    case 0:
                        return;
                    default:
                        System.out.println("无效选择，请重新输入！");
                }
            } catch (NumberFormatException e) {
                System.out.println("请输入有效的数字！");
            }
        }
    }
    
    private void queryByTitle() {
        System.out.print("请输入课程名称（支持模糊匹配）：");
        String title = scanner.nextLine().trim();
        
        if (title.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<Course> courses = courseDAO.findByTitle(title);
        displayCourseResults(courses, "名称包含 '" + title + "' 的课程");
    }
    
    private void queryByUniversity() {
        System.out.print("请输入开课学校名称：");
        String university = scanner.nextLine().trim();
        
        if (university.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<Course> courses = courseDAO.findByUniversity(university);
        displayCourseResults(courses, "开课学校为 '" + university + "' 的课程");
    }
    
    private void queryByCategory() {
        System.out.print("请输入课程分类：");
        String category = scanner.nextLine().trim();
        
        if (category.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<Course> courses = courseDAO.findByCategory(category);
        displayCourseResults(courses, "分类为 '" + category + "' 的课程");
    }
    
    private void queryAll() {
        List<Course> courses = courseDAO.getAllCourses();
        displayCourseResults(courses, "所有课程信息");
    }
    
    private void displayCourseResults(List<Course> courses, String title) {
        System.out.println("\n=== " + title + " ===");
        System.out.println("共找到 " + courses.size() + " 条记录");
        
        if (courses.isEmpty()) {
            System.out.println("没有找到匹配的记录");
            return;
        }
        
    
        System.out.println("+------+------------------------------+------------------------------+----------+----------+----------+");
        System.out.println("| ID   | 课程名称                     | 开课学校                    | 教师     | 学习人数 | 评分     |");
        System.out.println("+------+------------------------------+------------------------------+----------+----------+----------+");
        
    
        for (Course course : courses) {
            System.out.printf("| %-4d | %-28s | %-28s | %-8s | %-8s | %-8s |\n",
                    course.getId(),
                    truncateString(course.getTitle(), 28),
                    truncateString(course.getUniversity(), 28),
                    truncateString(course.getTeacher(), 8),
                    truncateString(course.getStudentCount(), 8),
                    truncateString(course.getRating(), 8));
        }
        
        System.out.println("+------+------------------------------+------------------------------+----------+----------+----------+");
    }
    
    private String truncateString(String str, int maxLength) {
        if (str == null) {
            return "";
        }
        if (str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength - 1) + "…";
    }
}