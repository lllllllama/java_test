package com.university.service;
import com.university.dao.UniversityDAO;
import com.university.model.University;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
public class DataExportService {
    private UniversityDAO universityDAO;
    
    public DataExportService() {
        this.universityDAO = new UniversityDAO();
    }
    
    public void showExportMenu() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== 数据导出模块 ===");
            System.out.println("1. 导出所有数据为CSV");
            System.out.println("2. 导出所有数据为Excel");
            System.out.println("3. 导出查询结果为CSV");
            System.out.println("4. 导出查询结果为Excel");
            System.out.println("0. 返回主菜单");
            System.out.print("请选择导出方式：");
            
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        exportAllToCSV();
                        break;
                    case 2:
                        exportAllToExcel();
                        break;
                    case 3:
                        exportQueryToCSV(scanner);
                        break;
                    case 4:
                        exportQueryToExcel(scanner);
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
    
    private void exportAllToCSV() {
        String fileName = "universities_all_" + System.currentTimeMillis() + ".csv";
        List<University> universities = universityDAO.getAllUniversities();
        
        if (universities.isEmpty()) {
            System.out.println("没有数据可导出！");
            return;
        }
        
        boolean success = exportToCSV(universities, fileName);
        if (success) {
            System.out.println("成功导出 " + universities.size() + " 条数据到文件：" + fileName);
        } else {
            System.out.println("导出失败！");
        }
    }
    
    private void exportAllToExcel() {
        String fileName = "universities_all_" + System.currentTimeMillis() + ".xls";
        List<University> universities = universityDAO.getAllUniversities();
        
        if (universities.isEmpty()) {
            System.out.println("没有数据可导出！");
            return;
        }
        
        boolean success = exportToExcel(universities, fileName);
        if (success) {
            System.out.println("成功导出 " + universities.size() + " 条数据到文件：" + fileName);
        } else {
            System.out.println("导出失败！");
        }
    }
    
    private void exportQueryToCSV(java.util.Scanner scanner) {
        System.out.println("\n=== 选择查询条件 ===");
        System.out.println("1. 按名称查询");
        System.out.println("2. 按地区查询");
        System.out.println("3. 按主管部门查询");
        System.out.println("4. 按办学层次查询");
        System.out.print("请选择查询方式：");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            List<University> universities = null;
            
            switch (choice) {
                case 1:
                    System.out.print("请输入大学名称：");
                    String name = scanner.nextLine();
                    universities = universityDAO.findByName(name);
                    break;
                case 2:
                    System.out.print("请输入地区：");
                    String location = scanner.nextLine();
                    universities = universityDAO.findByLocation(location);
                    break;
                case 3:
                    System.out.print("请输入主管部门：");
                    String department = scanner.nextLine();
                    universities = universityDAO.findByDepartment(department);
                    break;
                case 4:
                    System.out.print("请输入办学层次：");
                    String level = scanner.nextLine();
                    universities = universityDAO.findByLevel(level);
                    break;
                default:
                    System.out.println("无效选择！");
                    return;
            }
            
            if (universities == null || universities.isEmpty()) {
                System.out.println("没有找到匹配的数据！");
                return;
            }
            
            String fileName = "universities_query_" + System.currentTimeMillis() + ".csv";
            boolean success = exportToCSV(universities, fileName);
            if (success) {
                System.out.println("成功导出 " + universities.size() + " 条数据到文件：" + fileName);
            } else {
                System.out.println("导出失败！");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("请输入有效的数字！");
        }
    }
    
    private void exportQueryToExcel(java.util.Scanner scanner) {
        System.out.println("\n=== 选择查询条件 ===");
        System.out.println("1. 按名称查询");
        System.out.println("2. 按地区查询");
        System.out.println("3. 按主管部门查询");
        System.out.println("4. 按办学层次查询");
        System.out.print("请选择查询方式：");
        
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            List<University> universities = null;
            
            switch (choice) {
                case 1:
                    System.out.print("请输入大学名称：");
                    String name = scanner.nextLine();
                    universities = universityDAO.findByName(name);
                    break;
                case 2:
                    System.out.print("请输入地区：");
                    String location = scanner.nextLine();
                    universities = universityDAO.findByLocation(location);
                    break;
                case 3:
                    System.out.print("请输入主管部门：");
                    String department = scanner.nextLine();
                    universities = universityDAO.findByDepartment(department);
                    break;
                case 4:
                    System.out.print("请输入办学层次：");
                    String level = scanner.nextLine();
                    universities = universityDAO.findByLevel(level);
                    break;
                default:
                    System.out.println("无效选择！");
                    return;
            }
            
            if (universities == null || universities.isEmpty()) {
                System.out.println("没有找到匹配的数据！");
                return;
            }
            
            String fileName = "universities_query_" + System.currentTimeMillis() + ".xls";
            boolean success = exportToExcel(universities, fileName);
            if (success) {
                System.out.println("成功导出 " + universities.size() + " 条数据到文件：" + fileName);
            } else {
                System.out.println("导出失败！");
            }
            
        } catch (NumberFormatException e) {
            System.out.println("请输入有效的数字！");
        }
    }
    
    private boolean exportToCSV(List<University> universities, String fileName) {
        try {
            Writer writer = new OutputStreamWriter(new FileOutputStream(fileName), "GBK");
            CSVPrinter csvPrinter = new CSVPrinter(writer, CSVFormat.DEFAULT.withHeader("学校名称", "学校标识码", "主管部门", "所在地", "办学层次", "备注"));
            
            for (University university : universities) {
                csvPrinter.printRecord(
                    university.getName(),
                    university.getCode(),
                    university.getDepartment(),
                    university.getLocation(),
                    university.getLevel(),
                    university.getRemark()
                );
            }
            
            csvPrinter.flush();
            csvPrinter.close();
            writer.close();
            
            return true;
        } catch (IOException e) {
            System.err.println("CSV导出失败: " + e.getMessage());
            return false;
        }
    }
    
    private boolean exportToExcel(List<University> universities, String fileName) {
        try {
            jxl.write.WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
            jxl.write.WritableSheet sheet = workbook.createSheet("大学信息", 0);
            
        
            jxl.write.WritableFont headerFont = new jxl.write.WritableFont(jxl.write.WritableFont.ARIAL, 12, jxl.write.WritableFont.BOLD);
            jxl.write.WritableCellFormat headerFormat = new jxl.write.WritableCellFormat(headerFont);
            headerFormat.setBackground(jxl.format.Colour.GREY_25_PERCENT);
            
        
            jxl.write.Label label1 = new jxl.write.Label(0, 0, "学校名称", headerFormat);
            jxl.write.Label label2 = new jxl.write.Label(1, 0, "学校标识码", headerFormat);
            jxl.write.Label label3 = new jxl.write.Label(2, 0, "主管部门", headerFormat);
            jxl.write.Label label4 = new jxl.write.Label(3, 0, "所在地", headerFormat);
            jxl.write.Label label5 = new jxl.write.Label(4, 0, "办学层次", headerFormat);
            jxl.write.Label label6 = new jxl.write.Label(5, 0, "备注", headerFormat);
            
            sheet.addCell(label1);
            sheet.addCell(label2);
            sheet.addCell(label3);
            sheet.addCell(label4);
            sheet.addCell(label5);
            sheet.addCell(label6);
            
        
            sheet.setColumnView(0, 30);
            sheet.setColumnView(1, 15);
            sheet.setColumnView(2, 25);
            sheet.setColumnView(3, 15);
            sheet.setColumnView(4, 15);
            sheet.setColumnView(5, 20);
            
        
            for (int i = 0; i < universities.size(); i++) {
                University university = universities.get(i);
                int row = i + 1;
                
                sheet.addCell(new jxl.write.Label(0, row, university.getName()));
                sheet.addCell(new jxl.write.Label(1, row, university.getCode()));
                sheet.addCell(new jxl.write.Label(2, row, university.getDepartment()));
                sheet.addCell(new jxl.write.Label(3, row, university.getLocation()));
                sheet.addCell(new jxl.write.Label(4, row, university.getLevel()));
                sheet.addCell(new jxl.write.Label(5, row, university.getRemark()));
            }
            
            workbook.write();
            workbook.close();
            
            return true;
        } catch (Exception e) {
            System.err.println("Excel导出失败: " + e.getMessage());
            return false;
        }
    }
}