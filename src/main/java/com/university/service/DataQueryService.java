package com.university.service;
import com.university.dao.UniversityDAO;
import com.university.model.University;
import java.util.List;
import java.util.Scanner;
public class DataQueryService {
    private UniversityDAO universityDAO;
    private Scanner scanner;
    
    public DataQueryService() {
        this.universityDAO = new UniversityDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public void showQueryMenu() {
        while (true) {
            System.out.println("\n=== 数据查询模块 ===");
            System.out.println("1. 按名称查询（支持模糊匹配）");
            System.out.println("2. 按地区查询");
            System.out.println("3. 按主管部门查询");
            System.out.println("4. 按办学层次查询");
            System.out.println("5. 查看所有大学信息");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择查询方式：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        queryByName();
                        break;
                    case 2:
                        queryByLocation();
                        break;
                    case 3:
                        queryByDepartment();
                        break;
                    case 4:
                        queryByLevel();
                        break;
                    case 5:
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
    
    private void queryByName() {
        System.out.print("请输入大学名称（支持模糊匹配）：");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<University> universities = universityDAO.findByName(name);
        displayQueryResults(universities, "名称包含 '" + name + "' 的大学");
    }
    
    private void queryByLocation() {
        System.out.print("请输入地区名称：");
        String location = scanner.nextLine().trim();
        
        if (location.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<University> universities = universityDAO.findByLocation(location);
        displayQueryResults(universities, "位于 '" + location + "' 的大学");
    }
    
    private void queryByDepartment() {
        System.out.print("请输入主管部门：");
        String department = scanner.nextLine().trim();
        
        if (department.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<University> universities = universityDAO.findByDepartment(department);
        displayQueryResults(universities, "主管部门为 '" + department + "' 的大学");
    }
    
    private void queryByLevel() {
        System.out.print("请输入办学层次（如：本科、专科、民办、公办）：");
        String level = scanner.nextLine().trim();
        
        if (level.isEmpty()) {
            System.out.println("查询条件不能为空！");
            return;
        }
        
        List<University> universities = universityDAO.findByLevel(level);
        displayQueryResults(universities, "办学层次包含 '" + level + "' 的大学");
    }
    
    private void queryAll() {
        List<University> universities = universityDAO.getAllUniversities();
        displayQueryResults(universities, "所有大学信息");
    }
    
    private void displayQueryResults(List<University> universities, String title) {
        System.out.println("\n=== " + title + " ===");
        System.out.println("共找到 " + universities.size() + " 条记录");
        
        if (universities.isEmpty()) {
            System.out.println("没有找到匹配的记录");
            return;
        }
        
    
        System.out.println("+------+------------------------------+------------+------------------------------+----------+----------+----------+");
        System.out.println("| ID   | 学校名称                     | 学校标识码 | 主管部门                    | 所在地   | 办学层次 | 备注     |");
        System.out.println("+------+------------------------------+------------+------------------------------+----------+----------+----------+");
        
    
        for (University university : universities) {
            System.out.printf("| %-4d | %-28s | %-10s | %-28s | %-8s | %-8s | %-8s |\n",
                    university.getId(),
                    truncateString(university.getName(), 28),
                    truncateString(university.getCode(), 10),
                    truncateString(university.getDepartment(), 28),
                    truncateString(university.getLocation(), 8),
                    truncateString(university.getLevel(), 8),
                    truncateString(university.getRemark(), 8));
        }
        
        System.out.println("+------+------------------------------+------------+------------------------------+----------+----------+----------+");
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