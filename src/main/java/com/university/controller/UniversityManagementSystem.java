package com.university.controller;

import com.university.model.User;
import com.university.service.*;
import com.university.util.DatabaseUtil;

import java.util.Scanner;

public class UniversityManagementSystem {
    private UserService userService;
    private DataCollectionService dataCollectionService;
    private DataQueryService dataQueryService;
    private DataStatisticsService dataStatisticsService;
    private DataExportService dataExportService;
    private WebCrawlerService webCrawlerService;
    private MOOCCrawlerService moocCrawlerService;
    private CourseQueryService courseQueryService;
    private CourseStatisticsService courseStatisticsService;
    private Scanner scanner;
    private String currentUser;
    
    public UniversityManagementSystem() {
        this.userService = new UserService();
        this.dataCollectionService = new DataCollectionService();
        this.dataQueryService = new DataQueryService();
        this.dataStatisticsService = new DataStatisticsService();
        this.dataExportService = new DataExportService();
        this.webCrawlerService = new WebCrawlerService();
        this.moocCrawlerService = new MOOCCrawlerService();
        this.courseQueryService = new CourseQueryService();
        this.courseStatisticsService = new CourseStatisticsService();
        this.scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        UniversityManagementSystem system = new UniversityManagementSystem();
        system.start();
    }
    
    private void start() {
        System.out.println("========================================");
        System.out.println("     中国大学信息管理系统");
        System.out.println("     Java程序设计强化训练项目");
        System.out.println("========================================");
        System.out.println();
        
        if (!DatabaseUtil.testConnection()) {
            System.out.println("数据库连接失败！请检查数据库配置。");
            System.out.println("1. 确保MySQL服务已启动");
            System.out.println("2. 确保数据库university_management已创建");
            System.out.println("3. 检查DatabaseUtil中的连接配置");
            return;
        }
        System.out.println("数据库连接成功！");
        System.out.println();
        
        if (!login()) {
            return;
        }
        
        showMainMenu();
    }
    
    private boolean login() {
        System.out.println("=== 用户登录 ===");
        
        int maxAttempts = 3;
        int attempts = 0;
        
        while (attempts < maxAttempts) {
            System.out.print("请输入用户名：");
            String username = scanner.nextLine().trim();
            
            System.out.print("请输入密码：");
            String password = scanner.nextLine().trim();
            
            User user = userService.login(username, password);
            if (user != null) {
                currentUser = username;
                System.out.println("登录成功！欢迎，" + username + "！");
                return true;
            }
            
            attempts++;
            if (attempts < maxAttempts) {
                System.out.println("登录失败，请重试。");
            }
        }
        
        System.out.println("登录失败次数过多，程序退出。");
        return false;
    }
    
    private void showMainMenu() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("     中国大学信息管理系统 - 主菜单");
            System.out.println("     当前用户：" + currentUser);
            System.out.println("========================================");
            System.out.println("1. 用户认证管理");
            System.out.println("2. 数据采集模块");
            System.out.println("3. 大学信息查询");
            System.out.println("4. 大学信息统计");
            System.out.println("5. 数据导出模块");
            System.out.println("6. 网络爬取模块");
            System.out.println("0. 退出系统");
            System.out.println("========================================");
            System.out.print("请选择功能模块（0-6）：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        showUserMenu();
                        break;
                    case 2:
                        showDataCollectionMenu();
                        break;
                    case 3:
                        dataQueryService.showQueryMenu();
                        break;
                    case 4:
                        dataStatisticsService.showStatisticsMenu();
                        break;
                    case 5:
                        dataExportService.showExportMenu();
                        break;
                    case 6:
                        showWebCrawlerMenu();
                        break;
                    case 0:
                        logout();
                        return;
                    default:
                        System.out.println("无效选择，请输入0-6之间的数字！");
                }
            } catch (NumberFormatException e) {
                System.out.println("请输入有效的数字！");
            }
        }
    }
    
    private void showUserMenu() {
        while (true) {
            System.out.println("\n=== 用户认证管理 ===");
            System.out.println("1. 修改密码");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择操作：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        changePassword();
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
    
    private void changePassword() {
        System.out.println("\n=== 修改密码 ===");
        System.out.print("请输入原密码：");
        String oldPassword = scanner.nextLine().trim();
        
        System.out.print("请输入新密码（≥6位）：");
        String newPassword = scanner.nextLine().trim();
        
        System.out.print("请确认新密码：");
        String confirmPassword = scanner.nextLine().trim();
        
        if (!newPassword.equals(confirmPassword)) {
            System.out.println("两次输入的新密码不一致！");
            return;
        }
        
        boolean success = userService.changePassword(currentUser, oldPassword, newPassword);
        if (success) {
            System.out.println("密码修改成功！");
        } else {
            System.out.println("密码修改失败！");
        }
    }
    
    private void showDataCollectionMenu() {
        while (true) {
            System.out.println("\n=== 数据采集模块 ===");
            System.out.println("1. 控制台批量输入");
            System.out.println("2. CSV文件导入");
            System.out.println("3. Excel文件导入");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择采集方式：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        dataCollectionService.consoleBatchInput();
                        break;
                    case 2:
                        importCSV();
                        break;
                    case 3:
                        importExcel();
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
    
    private void importCSV() {
        System.out.print("请输入CSV文件路径：");
        String filePath = scanner.nextLine().trim();
        dataCollectionService.importFromCSV(filePath);
    }
    
    private void importExcel() {
        System.out.print("请输入Excel文件路径：");
        String filePath = scanner.nextLine().trim();
        dataCollectionService.importFromExcel(filePath);
    }
    
    private void showWebCrawlerMenu() {
        while (true) {
            System.out.println("\n=== 网络爬取模块 ===");
            System.out.println("1. 爬取武汉纺织大学计算机学院网站");
            System.out.println("2. 爬取武纺计院师资信息");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择爬取源：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        webCrawlerService.crawlWTUCSAI();
                        break;
                    case 2:
                        webCrawlerService.crawlWTUTeachers();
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
    
    private void crawlMOOCByKeyword() {
        System.out.print("请输入搜索关键词：");
        String keyword = scanner.nextLine().trim();
        if (keyword.isEmpty()) {
            System.out.println("关键词不能为空！");
            return;
        }
        moocCrawlerService.crawlCoursesByKeyword(keyword);
    }
    
    private void logout() {
        System.out.println("\n=== 退出系统 ===");
        System.out.println("感谢使用中国大学信息管理系统！");
        System.out.println("再见，" + currentUser + "！");
        scanner.close();
    }
}