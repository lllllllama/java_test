package com.university.service;
import com.university.dao.UniversityDAO;
import com.university.model.University;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class DataCollectionService {
    private UniversityDAO universityDAO;
    private Scanner scanner;
    
    public DataCollectionService() {
        this.universityDAO = new UniversityDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public void consoleBatchInput() {
        System.out.println("=== 控制台批量输入大学信息 ===");
        System.out.println("请输入大学信息，格式：学校名称,学校标识码,主管部门,所在地,办学层次,备注");
        System.out.println("字段间用逗号或制表符分隔，输入 'end' 结束输入：");
        System.out.println();
        System.out.println("示例输入：");
        System.out.println("复旦大学,4111010246,教育部,上海市,本科");
        System.out.println("上海交通大学,4111010248,教育部,上海市,本科");
        System.out.println("同济大学,4111010247,教育部,上海市,本科");
        System.out.println("end");
        System.out.println();
        
        List<University> universities = new ArrayList<>();
        int successCount = 0;
        int failCount = 0;
        
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if ("end".equalsIgnoreCase(line)) {
                break;
            }
            
            if (line.isEmpty()) {
                continue;
            }
            
            University university = parseLineToUniversity(line);
            if (university != null) {
            
                if (universityDAO.existsByName(university.getName())) {
                    System.out.println("失败：大学名称 '" + university.getName() + "' 已存在");
                    failCount++;
                    continue;
                }
                
                if (universityDAO.existsByCode(university.getCode())) {
                    System.out.println("失败：学校标识码 '" + university.getCode() + "' 已存在");
                    failCount++;
                    continue;
                }
                
                universities.add(university);
                successCount++;
                System.out.println("成功添加：" + university.getName());
            } else {
                System.out.println("数据格式错误：" + line);
                failCount++;
            }
        }
        
        if (!universities.isEmpty()) {
            int[] results = universityDAO.batchAddUniversities(universities);
            System.out.println("\n=== 输入结果 ===");
            System.out.println("成功输入 " + successCount + " 条数据到数据库");
            System.out.println("失败 " + failCount + " 条数据");
        } else {
            System.out.println("没有输入有效数据");
        }
    }
    
    private University parseLineToUniversity(String line) {
        String[] fields = line.split("[,\t]+");
        if (fields.length < 5) {
            return null;
        }
        
        try {
            String name = fields[0].trim();
            String code = fields[1].trim();
            String department = fields.length > 2 ? fields[2].trim() : "";
            String location = fields.length > 3 ? fields[3].trim() : "";
            String level = fields.length > 4 ? fields[4].trim() : "";
            String remark = fields.length > 5 ? fields[5].trim() : "";
            
            if (name.isEmpty() || code.isEmpty()) {
                return null;
            }
            
            return new University(name, code, department, location, level, remark);
        } catch (Exception e) {
            return null;
        }
    }
    
    public void importFromCSV(String filePath) {
        System.out.println("=== CSV文件导入 ===");
        System.out.println("正在导入文件：" + filePath);
        
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("文件不存在：" + filePath);
            return;
        }
        
        List<University> universities = new ArrayList<>();
        int successCount = 0;
        int failCount = 0;
        int skipCount = 0;
        
        try (Reader reader = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8);
             CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            
            for (CSVRecord record : csvParser) {
                try {
                    String name = record.get("学校名称");
                    String code = record.get("学校标识码");
                    String department = record.get("主管部门");
                    String location = record.get("所在地");
                    String level = record.get("办学层次");
                    String remark = record.get("备注");
                    
                    if (name.isEmpty() || code.isEmpty()) {
                        skipCount++;
                        continue;
                    }
                    
                    University university = new University(name, code, department, location, level, remark);
                    
                
                    if (universityDAO.existsByName(name)) {
                        System.out.println("跳过：大学名称 '" + name + "' 已存在");
                        skipCount++;
                        continue;
                    }
                    
                    if (universityDAO.existsByCode(code)) {
                        System.out.println("跳过：学校标识码 '" + code + "' 已存在");
                        skipCount++;
                        continue;
                    }
                    
                    universities.add(university);
                    successCount++;
                    
                } catch (Exception e) {
                    System.out.println("解析记录失败：" + record.getRecordNumber());
                    failCount++;
                }
            }
            
        
            if (!universities.isEmpty()) {
                int[] results = universityDAO.batchAddUniversities(universities);
                System.out.println("\n=== 导入结果 ===");
                System.out.println("成功导入 " + successCount + " 条数据");
                System.out.println("跳过 " + skipCount + " 条数据（重复或无效）");
                System.out.println("失败 " + failCount + " 条数据");
            } else {
                System.out.println("没有有效数据可导入");
            }
            
        } catch (IOException e) {
            System.err.println("CSV文件读取失败: " + e.getMessage());
        }
    }
    
    public void importFromExcel(String filePath) {
        System.out.println("=== Excel文件导入 ===");
        System.out.println("正在导入文件：" + filePath);
        
        File file = new File(filePath);
        if (!file.exists()) {
            System.out.println("文件不存在：" + filePath);
            return;
        }
        
        List<University> universities = new ArrayList<>();
        int successCount = 0;
        int failCount = 0;
        int skipCount = 0;
        
        try {
            jxl.Workbook workbook = jxl.Workbook.getWorkbook(file);
            jxl.Sheet sheet = workbook.getSheet(0);
            
        
            for (int i = 1; i < sheet.getRows(); i++) {
                try {
                    String name = sheet.getCell(0, i).getContents().trim();
                    String code = sheet.getCell(1, i).getContents().trim();
                    String department = sheet.getCell(2, i).getContents().trim();
                    String location = sheet.getCell(3, i).getContents().trim();
                    String level = sheet.getCell(4, i).getContents().trim();
                    String remark = sheet.getCell(5, i).getContents().trim();
                    
                    if (name.isEmpty() || code.isEmpty()) {
                        skipCount++;
                        continue;
                    }
                    
                    University university = new University(name, code, department, location, level, remark);
                    
                
                    if (universityDAO.existsByName(name)) {
                        System.out.println("跳过：大学名称 '" + name + "' 已存在");
                        skipCount++;
                        continue;
                    }
                    
                    if (universityDAO.existsByCode(code)) {
                        System.out.println("跳过：学校标识码 '" + code + "' 已存在");
                        skipCount++;
                        continue;
                    }
                    
                    universities.add(university);
                    successCount++;
                    
                } catch (Exception e) {
                    System.out.println("解析第 " + (i + 1) + " 行失败");
                    failCount++;
                }
            }
            
            workbook.close();
            
        
            if (!universities.isEmpty()) {
                int[] results = universityDAO.batchAddUniversities(universities);
                System.out.println("\n=== 导入结果 ===");
                System.out.println("成功导入 " + successCount + " 条数据");
                System.out.println("跳过 " + skipCount + " 条数据（重复或无效）");
                System.out.println("失败 " + failCount + " 条数据");
            } else {
                System.out.println("没有有效数据可导入");
            }
            
        } catch (Exception e) {
            System.err.println("Excel文件读取失败: " + e.getMessage());
        }
    }
}