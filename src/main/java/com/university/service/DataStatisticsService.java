package com.university.service;
import com.university.dao.UniversityDAO;
import java.util.List;
import java.util.Scanner;
public class DataStatisticsService {
    private UniversityDAO universityDAO;
    private Scanner scanner;
    
    public DataStatisticsService() {
        this.universityDAO = new UniversityDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public void showStatisticsMenu() {
        while (true) {
            System.out.println("\n=== 数据统计模块 ===");
            System.out.println("1. 各地区大学数量统计");
            System.out.println("2. 各办学层次大学数量统计");
            System.out.println("3. 各主管部门大学数量统计");
            System.out.println("4. 综合统计报告");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择统计方式：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        statisticsByLocation();
                        break;
                    case 2:
                        statisticsByLevel();
                        break;
                    case 3:
                        statisticsByDepartment();
                        break;
                    case 4:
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
    
    private void statisticsByLocation() {
        System.out.println("\n=== 各地区大学数量统计 ===");
        
        List<Object[]> results = universityDAO.countByLocation();
        
        if (results.isEmpty()) {
            System.out.println("没有统计数据");
            return;
        }
        
        System.out.println("+----------+----------+");
        System.out.println("| 地区     | 大学数量 |");
        System.out.println("+----------+----------+");
        
        int total = 0;
        for (Object[] row : results) {
            String location = (String) row[0];
            int count = (Integer) row[1];
            total += count;
            
            System.out.printf("| %-8s | %-8d |\n", location, count);
        }
        
        System.out.println("+----------+----------+");
        System.out.println("总计：" + total + " 所大学");
        System.out.println("涉及地区：" + results.size() + " 个");
    }
    
    private void statisticsByLevel() {
        System.out.println("\n=== 各办学层次大学数量统计 ===");
        
        List<Object[]> results = universityDAO.countByLevel();
        
        if (results.isEmpty()) {
            System.out.println("没有统计数据");
            return;
        }
        
        System.out.println("+----------+----------+");
        System.out.println("| 办学层次 | 大学数量 |");
        System.out.println("+----------+----------+");
        
        int total = 0;
        for (Object[] row : results) {
            String level = (String) row[0];
            int count = (Integer) row[1];
            total += count;
            
            System.out.printf("| %-8s | %-8d |\n", level, count);
        }
        
        System.out.println("+----------+----------+");
        System.out.println("总计：" + total + " 所大学");
        System.out.println("办学层次类型：" + results.size() + " 种");
    }
    
    private void statisticsByDepartment() {
        System.out.println("\n=== 各主管部门大学数量统计 ===");
        
        List<Object[]> results = universityDAO.countByDepartment();
        
        if (results.isEmpty()) {
            System.out.println("没有统计数据");
            return;
        }
        
        System.out.println("+------------------------------+----------+");
        System.out.println("| 主管部门                    | 大学数量 |");
        System.out.println("+------------------------------+----------+");
        
        int total = 0;
        for (Object[] row : results) {
            String department = (String) row[0];
            int count = (Integer) row[1];
            total += count;
            
            System.out.printf("| %-28s | %-8d |\n", department, count);
        }
        
        System.out.println("+------------------------------+----------+");
        System.out.println("总计：" + total + " 所大学");
        System.out.println("主管部门数量：" + results.size() + " 个");
    }
    
    private void comprehensiveStatistics() {
        System.out.println("\n=== 综合统计报告 ===");
        System.out.println("报告生成时间：" + java.time.LocalDateTime.now().toString().substring(0, 19));
        System.out.println();
        
    
        List<Object[]> locationStats = universityDAO.countByLocation();
        List<Object[]> levelStats = universityDAO.countByLevel();
        List<Object[]> departmentStats = universityDAO.countByDepartment();
        
        int totalUniversities = 0;
        for (Object[] row : locationStats) {
            totalUniversities += (Integer) row[1];
        }
        
        System.out.println("=== 总体概况 ===");
        System.out.println("大学总数：" + totalUniversities + " 所");
        System.out.println("覆盖地区：" + locationStats.size() + " 个");
        System.out.println("办学层次：" + levelStats.size() + " 种");
        System.out.println("主管部门：" + departmentStats.size() + " 个");
        System.out.println();
        
    
        System.out.println("=== 地区分布 TOP 5 ===");
        System.out.println("+----------+----------+--------+");
        System.out.println("| 地区     | 大学数量 | 占比   |");
        System.out.println("+----------+----------+--------+");
        
        for (int i = 0; i < Math.min(5, locationStats.size()); i++) {
            Object[] row = locationStats.get(i);
            String location = (String) row[0];
            int count = (Integer) row[1];
            double percentage = (double) count / totalUniversities * 100;
            
            System.out.printf("| %-8s | %-8d | %-5.1f%% |\n", location, count, percentage);
        }
        System.out.println("+----------+----------+--------+");
        System.out.println();
        
    
        System.out.println("=== 办学层次分布 ===");
        System.out.println("+----------+----------+--------+");
        System.out.println("| 办学层次 | 大学数量 | 占比   |");
        System.out.println("+----------+----------+--------+");
        
        for (Object[] row : levelStats) {
            String level = (String) row[0];
            int count = (Integer) row[1];
            double percentage = (double) count / totalUniversities * 100;
            
            System.out.printf("| %-8s | %-8d | %-5.1f%% |\n", level, count, percentage);
        }
        System.out.println("+----------+----------+--------+");
        System.out.println();
        
    
        System.out.println("=== 主管部门分布 TOP 5 ===");
        System.out.println("+------------------------------+----------+--------+");
        System.out.println("| 主管部门                    | 大学数量 | 占比   |");
        System.out.println("+------------------------------+----------+--------+");
        
        for (int i = 0; i < Math.min(5, departmentStats.size()); i++) {
            Object[] row = departmentStats.get(i);
            String department = (String) row[0];
            int count = (Integer) row[1];
            double percentage = (double) count / totalUniversities * 100;
            
            System.out.printf("| %-28s | %-8d | %-5.1f%% |\n", department, count, percentage);
        }
        System.out.println("+------------------------------+----------+--------+");
        System.out.println();
        
        System.out.println("=== 统计总结 ===");
        System.out.println("1. 地区分布：");
        Object[] topLocation = locationStats.get(0);
        System.out.println("   - 大学最多的地区是：" + topLocation[0] + "（" + topLocation[1] + " 所）");
        
        System.out.println("2. 办学层次：");
        for (Object[] row : levelStats) {
            String level = (String) row[0];
            if (level.contains("本科")) {
                System.out.println("   - 本科院校：" + row[1] + " 所");
            } else if (level.contains("专科")) {
                System.out.println("   - 专科院校：" + row[1] + " 所");
            } else if (level.contains("民办")) {
                System.out.println("   - 民办院校：" + row[1] + " 所");
            }
        }
        
        System.out.println("3. 主管部门：");
        Object[] topDepartment = departmentStats.get(0);
        System.out.println("   - 管理院校最多的部门是：" + topDepartment[0] + "（" + topDepartment[1] + " 所）");
    }
}