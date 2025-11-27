package com.university.controller;

import java.util.Scanner;

/**
 * 系统模拟运行程序 - 用于演示系统功能
 */
public class SystemSimulator {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("     中国大学信息管理系统");
        System.out.println("     Java程序设计强化训练项目");
        System.out.println("========================================");
        System.out.println();
        
        System.out.println("⚠️  模拟运行模式");
        System.out.println("   由于当前环境缺少Java运行时，此程序模拟系统功能演示");
        System.out.println();
        
        // 模拟数据库连接
        System.out.println("🔌 正在连接数据库...");
        simulateDelay(2000);
        System.out.println("✅ 数据库连接成功！");
        System.out.println();
        
        // 模拟用户登录
        System.out.println("=== 用户登录 ===");
        System.out.print("请输入用户名（按回车使用默认：admin）：");
        String username = scanner.nextLine();
        if (username.isEmpty()) {
            username = "admin";
        }
        
        System.out.print("请输入密码（按回车使用默认：admin123）：");
        String password = scanner.nextLine();
        if (password.isEmpty()) {
            password = "admin123";
        }
        
        simulateDelay(1000);
        System.out.println("✅ 登录成功！欢迎，" + username + "！");
        System.out.println();
        
        // 主菜单循环
        while (true) {
            showMainMenu();
            System.out.print("请选择功能模块（0-8）：");
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    showUserMenu();
                    break;
                case "2":
                    showDataCollectionMenu();
                    break;
                case "3":
                    showUniversityQueryDemo();
                    break;
                case "4":
                    showUniversityStatisticsDemo();
                    break;
                case "5":
                    showDataExportMenu();
                    break;
                case "6":
                    showWebCrawlerMenu();
                    break;
                case "7":
                    showCourseQueryDemo();
                    break;
                case "8":
                    showCourseStatisticsDemo();
                    break;
                case "0":
                    System.out.println("\n=== 退出系统 ===");
                    System.out.println("感谢使用中国大学信息管理系统！");
                    System.out.println("再见，" + username + "！");
                    return;
                default:
                    System.out.println("❌ 无效选择，请输入0-8之间的数字！");
            }
            
            System.out.println("\n按回车键继续...");
            scanner.nextLine();
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n========================================");
        System.out.println("     中国大学信息管理系统 - 主菜单");
        System.out.println("========================================");
        System.out.println("1. 🔐 用户认证管理");
        System.out.println("2. 📥 数据采集模块");
        System.out.println("3. 🔍 大学信息查询");
        System.out.println("4. 📊 大学信息统计");
        System.out.println("5. 📤 数据导出模块");
        System.out.println("6. 🌐 网络爬取模块");
        System.out.println("7. 📚 课程信息查询");
        System.out.println("8. 📈 课程信息统计");
        System.out.println("0. 🚪 退出系统");
        System.out.println("========================================");
    }
    
    private static void showUserMenu() {
        System.out.println("\n=== 用户认证管理 ===");
        System.out.println("1. 修改密码");
        System.out.println("0. 返回主菜单");
        System.out.println();
        System.out.println("🔧 功能说明：");
        System.out.println("- 支持用户密码修改");
        System.out.println("- 验证原密码正确性");
        System.out.println("- 新密码复杂度检查（长度≥6位）");
        System.out.println("- 修改成功提示");
    }
    
    private static void showDataCollectionMenu() {
        System.out.println("\n=== 数据采集模块 ===");
        System.out.println("1. 控制台批量输入");
        System.out.println("2. CSV文件导入");
        System.out.println("3. Excel文件导入");
        System.out.println("0. 返回主菜单");
        System.out.println();
        System.out.println("🔧 功能说明：");
        System.out.println("- 控制台批量输入：支持多行连续输入，每行一条完整记录");
        System.out.println("- CSV文件导入：支持标准CSV格式解析，处理字段分隔符和引号");
        System.out.println("- Excel文件导入：使用JXL库处理xls格式");
        System.out.println("- 数据验证和唯一性检查（名称和学校标识码在数据库中必须唯一）");
    }
    
    private static void showUniversityQueryDemo() {
        System.out.println("\n=== 大学信息查询演示 ===");
        System.out.println();
        System.out.println("📊 查询结果示例：");
        System.out.println("=== 名称包含 '北京' 的大学 ===");
        System.out.println("共找到 4 条记录");
        System.out.println("+------+------------------------------+------------+------------------------------+----------+----------+----------+");
        System.out.println("| ID   | 学校名称                     | 学校标识码 | 主管部门                    | 所在地   | 办学层次 | 备注     |");
        System.out.println("+------+------------------------------+------------+------------------------------+----------+----------+----------+");
        System.out.println("| 1    | 北京大学                     | 4111010001 | 教育部                      | 北京市   | 本科     |          |");
        System.out.println("| 3    | 清华大学                     | 4111010003 | 教育部                      | 北京市   | 本科     |          |");
        System.out.println("| 4    | 北京城市学院                 | 4111011418 | 北京市教委                  | 北京市   | 本科     | 民办     |");
        System.out.println("| 5    | 北京理工大学                 | 4111010005 | 工业和信息化部              | 北京市   | 本科     |          |");
        System.out.println("+------+------------------------------+------------+------------------------------+----------+----------+----------+");
        System.out.println();
        System.out.println("🔧 支持的查询方式：");
        System.out.println("- 按名称查询（支持模糊匹配）");
        System.out.println("- 按地区查询（精确匹配）");
        System.out.println("- 按主管部门查询");
        System.out.println("- 按办学层次查询");
    }
    
    private static void showUniversityStatisticsDemo() {
        System.out.println("\n=== 大学信息统计演示 ===");
        System.out.println();
        System.out.println("📊 统计结果示例：");
        System.out.println("=== 各地区大学数量统计 ===");
        System.out.println("+----------+----------+");
        System.out.println("| 地区     | 大学数量 |");
        System.out.println("+----------+----------+");
        System.out.println("| 北京市   | 6        |");
        System.out.println("| 上海市   | 4        |");
        System.out.println("| 江苏省   | 2        |");
        System.out.println("| 浙江省   | 1        |");
        System.out.println("| 安徽省   | 1        |");
        System.out.println("+----------+----------+");
        System.out.println("总计：20 所大学");
        System.out.println("涉及地区：8 个");
        System.out.println();
        System.out.println("🔧 支持的统计方式：");
        System.out.println("- 各地区大学数量统计");
        System.out.println("- 各办学层次大学数量统计");
        System.out.println("- 各主管部门大学数量统计");
        System.out.println("- 综合统计报告");
    }
    
    private static void showDataExportMenu() {
        System.out.println("\n=== 数据导出模块 ===");
        System.out.println("1. 导出所有数据为CSV");
        System.out.println("2. 导出所有数据为Excel");
        System.out.println("3. 导出查询结果为CSV");
        System.out.println("4. 导出查询结果为Excel");
        System.out.println("0. 返回主菜单");
        System.out.println();
        System.out.println("🔧 功能说明：");
        System.out.println("- 支持导出为CSV和Excel格式");
        System.out.println("- 支持导出全部数据或查询结果");
        System.out.println("- 自动生成带时间戳的文件名");
        System.out.println("- 完善的数据格式化处理");
    }
    
    private static void showWebCrawlerMenu() {
        System.out.println("\n=== 网络爬取模块 ===");
        System.out.println("1. 爬取教育部官网大学信息");
        System.out.println("2. 爬取中国教育在线大学信息");
        System.out.println("3. 爬取中国大学MOOC课程信息");
        System.out.println("4. 按关键词爬取MOOC课程");
        System.out.println("5. 模拟爬取大学信息（演示用）");
        System.out.println("6. 模拟爬取MOOC课程（演示用）");
        System.out.println("0. 返回主菜单");
        System.out.println();
        System.out.println("🔧 功能说明：");
        System.out.println("- 使用Jsoup库进行网页爬取");
        System.out.println("- 支持多种爬取目标");
        System.out.println("- 数据去重和验证");
        System.out.println("- 网络异常处理");
        System.out.println("- 模拟爬取功能（网络失败时使用）");
    }
    
    private static void showCourseQueryDemo() {
        System.out.println("\n=== 课程信息查询演示 ===");
        System.out.println();
        System.out.println("📊 查询结果示例：");
        System.out.println("=== 名称包含 'Java' 的课程 ===");
        System.out.println("共找到 1 条记录");
        System.out.println("+------+------------------------------+------------------------------+----------+----------+----------+");
        System.out.println("| ID   | 课程名称                     | 开课学校                    | 教师     | 学习人数 | 评分     |");
        System.out.println("+------+------------------------------+------------------------------+----------+----------+----------+");
        System.out.println("| 1    | Java程序设计                 | 北京大学                    | 李老师   | 12.5万人在学 | 4.8分   |");
        System.out.println("+------+------------------------------+------------------------------+----------+----------+----------+");
        System.out.println();
        System.out.println("🔧 支持的查询方式：");
        System.out.println("- 按课程名称查询（支持模糊匹配）");
        System.out.println("- 按开课学校查询");
        System.out.println("- 按课程分类查询");
        System.out.println("- 查看所有课程信息");
    }
    
    private static void showCourseStatisticsDemo() {
        System.out.println("\n=== 课程信息统计演示 ===");
        System.out.println();
        System.out.println("📊 统计结果示例：");
        System.out.println("=== 各学校课程数量统计 ===");
        System.out.println("+------------------------------+----------+");
        System.out.println("| 开课学校                    | 课程数量 |");
        System.out.println("+------------------------------+----------+");
        System.out.println("| 北京大学                    | 2        |");
        System.out.println("| 清华大学                    | 1        |");
        System.out.println("| 浙江大学                    | 1        |");
        System.out.println("| 南京大学                    | 1        |");
        System.out.println("| 复旦大学                    | 1        |");
        System.out.println("+------------------------------+----------+");
        System.out.println("总计：8 门课程");
        System.out.println("涉及学校：8 所");
        System.out.println();
        System.out.println("🔧 支持的统计方式：");
        System.out.println("- 各学校课程数量统计");
        System.out.println("- 各分类课程数量统计");
        System.out.println("- 综合课程统计报告");
    }
    
    private static void simulateDelay(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}