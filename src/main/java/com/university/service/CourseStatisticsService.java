package com.university.service;
import com.university.dao.CourseDAO;
import java.util.List;
import java.util.Scanner;
public class CourseStatisticsService {
    private CourseDAO courseDAO;
    private Scanner scanner;
    
    public CourseStatisticsService() {
        this.courseDAO = new CourseDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public void showCourseStatisticsMenu() {
        while (true) {
            System.out.println("\n=== 课程统计模块 ===");
            System.out.println("1. 各学校课程数量统计");
            System.out.println("2. 各分类课程数量统计");
            System.out.println("3. 综合课程统计报告");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择统计方式：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        statisticsByUniversity();
                        break;
                    case 2:
                        statisticsByCategory();
                        break;
                    case 3:
                        comprehensiveStatistics();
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
    
    private void statisticsByUniversity() {
        System.out.println("\n=== 各学校课程数量统计 ===");
        
        List<Object[]> results = courseDAO.countByUniversity();
        
        if (results.isEmpty()) {
            System.out.println("没有统计数据");
            return;
        }
        
        System.out.println("+------------------------------+----------+");
        System.out.println("| 开课学校                    | 课程数量 |");
        System.out.println("+------------------------------+----------+");
        
        int total = 0;
        for (Object[] row : results) {
            String university = (String) row[0];
            int count = (Integer) row[1];
            total += count;
            
            System.out.printf("| %-28s | %-8d |\n", university, count);
        }
        
        System.out.println("+------------------------------+----------+");
        System.out.println("总计：" + total + " 门课程");
        System.out.println("涉及学校：" + results.size() + " 所");
    }
    
    private void statisticsByCategory() {
        System.out.println("\n=== 各分类课程数量统计 ===");
        
        List<Object[]> results = courseDAO.countByCategory();
        
        if (results.isEmpty()) {
            System.out.println("没有统计数据");
            return;
        }
        
        System.out.println("+----------+----------+");
        System.out.println("| 课程分类 | 课程数量 |");
        System.out.println("+----------+----------+");
        
        int total = 0;
        for (Object[] row : results) {
            String category = (String) row[0];
            int count = (Integer) row[1];
            total += count;
            
            System.out.printf("| %-8s | %-8d |\n", category, count);
        }
        
        System.out.println("+----------+----------+");
        System.out.println("总计：" + total + " 门课程");
        System.out.println("课程分类：" + results.size() + " 种");
    }
    
    private void comprehensiveStatistics() {
        System.out.println("\n=== 综合课程统计报告 ===");
        System.out.println("报告生成时间：" + java.time.LocalDateTime.now().toString().substring(0, 19));
        System.out.println();
        
    
        List<Object[]> universityStats = courseDAO.countByUniversity();
        List<Object[]> categoryStats = courseDAO.countByCategory();
        
        int totalCourses = 0;
        for (Object[] row : universityStats) {
            totalCourses += (Integer) row[1];
        }
        
        System.out.println("=== 总体概况 ===");
        System.out.println("课程总数：" + totalCourses + " 门");
        System.out.println("开课学校：" + universityStats.size() + " 所");
        System.out.println("课程分类：" + categoryStats.size() + " 种");
        System.out.println();
        
    
        System.out.println("=== 开课学校分布 TOP 5 ===");
        System.out.println("+------------------------------+----------+--------+");
        System.out.println("| 开课学校                    | 课程数量 | 占比   |");
        System.out.println("+------------------------------+----------+--------+");
        
        for (int i = 0; i < Math.min(5, universityStats.size()); i++) {
            Object[] row = universityStats.get(i);
            String university = (String) row[0];
            int count = (Integer) row[1];
            double percentage = (double) count / totalCourses * 100;
            
            System.out.printf("| %-28s | %-8d | %-5.1f%% |\n", university, count, percentage);
        }
        System.out.println("+------------------------------+----------+--------+");
        System.out.println();
        
    
        System.out.println("=== 课程分类分布 ===");
        System.out.println("+----------+----------+--------+");
        System.out.println("| 课程分类 | 课程数量 | 占比   |");
        System.out.println("+----------+----------+--------+");
        
        for (Object[] row : categoryStats) {
            String category = (String) row[0];
            int count = (Integer) row[1];
            double percentage = (double) count / totalCourses * 100;
            
            System.out.printf("| %-8s | %-8d | %-5.1f%% |\n", category, count, percentage);
        }
        System.out.println("+----------+----------+--------+");
        System.out.println();
        
        System.out.println("=== 统计总结 ===");
        System.out.println("1. 开课学校分布：");
        Object[] topUniversity = universityStats.get(0);
        System.out.println("   - 开课最多的学校是：" + topUniversity[0] + "（" + topUniversity[1] + " 门课程）");
        
        System.out.println("2. 课程分类分布：");
        Object[] topCategory = categoryStats.get(0);
        System.out.println("   - 最热门的分类是：" + topCategory[0] + "（" + topCategory[1] + " 门课程）");
        
        System.out.println("3. 平均每校开课数：" + String.format("%.1f", (double) totalCourses / universityStats.size()) + " 门");
    }
}