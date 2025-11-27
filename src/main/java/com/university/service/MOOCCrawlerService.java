package com.university.service;
import com.university.dao.CourseDAO;
import com.university.model.Course;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MOOCCrawlerService {
    private CourseDAO courseDAO;
    
    public MOOCCrawlerService() {
        this.courseDAO = new CourseDAO();
    }
    
    /**
     * 爬取 MOOC 课程（使用 Jsoup）
     */
    public void crawlMOOCCourses() {
        System.out.println("=== 开始爬取中国大学MOOC课程信息 ===");
        System.out.println("注意：MOOC网站使用动态加载，Jsoup可能无法获取完整数据");
        
        try {
            String url = "https://www.icourse163.org/search.htm?search=计算机";
            System.out.println("正在访问：" + url);
            
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(30000)
                    .get();
            
            Elements courseElements = doc.select(".u-course-card, .course-card, [class*='course']");
            
            if (courseElements.isEmpty()) {
                System.out.println("网页使用动态加载，无法直接爬取");
                System.out.println("正在使用模拟数据...");
                simulateMOOCCrawl();
                return;
            }
            
            System.out.println("找到 " + courseElements.size() + " 个课程元素");
            
        } catch (IOException e) {
            System.err.println("网页爬取失败: " + e.getMessage());
            System.out.println("正在使用模拟数据...");
            simulateMOOCCrawl();
        }
    }
    
    /**
     * 按关键词爬取课程
     */
    public void crawlCoursesByKeyword(String keyword) {
        System.out.println("=== 开始爬取关键词 '" + keyword + "' 相关课程 ===");
        System.out.println("注意：MOOC网站使用动态加载，将使用模拟数据演示");
        
        // 由于MOOC使用动态加载，直接提供模拟数据
        System.out.println("正在生成与 '" + keyword + "' 相关的模拟课程数据...");
        
        List<Course> courses = new ArrayList<>();
        courses.add(new Course(
            keyword + "基础教程", 
            "北京大学", 
            "张教授", 
            "10万人在学", 
            "4.8分", 
            "https://www.icourse163.org", 
            keyword, 
            "本课程介绍" + keyword + "的基础知识"
        ));
        courses.add(new Course(
            keyword + "进阶实战", 
            "清华大学", 
            "李教授", 
            "8万人在学", 
            "4.9分", 
            "https://www.icourse163.org", 
            keyword, 
            "深入学习" + keyword + "的高级技术"
        ));
        courses.add(new Course(
            keyword + "项目开发", 
            "浙江大学", 
            "王教授", 
            "6万人在学", 
            "4.7分", 
            "https://www.icourse163.org", 
            keyword, 
            "通过实际项目掌握" + keyword
        ));
        
        int successCount = 0;
        List<Course> toAdd = new ArrayList<>();
        
        for (Course course : courses) {
            if (!courseDAO.existsByTitle(course.getTitle())) {
                toAdd.add(course);
                successCount++;
                System.out.println("生成课程：" + course.getTitle() + " - " + course.getUniversity());
            }
        }
        
        if (successCount > 0) {
            courseDAO.batchAddCourses(toAdd);
            System.out.println("\n=== 结果 ===");
            System.out.println("成功生成并导入 " + successCount + " 条课程数据");
        } else {
            System.out.println("课程已存在，无新数据导入");
        }
    }
    
    /**
     * 模拟 MOOC 课程爬取（演示用）
     */
    public void simulateMOOCCrawl() {
        System.out.println("=== 模拟MOOC课程爬取功能 ===");
        System.out.println("由于网络限制，这里提供模拟数据...");
        
        List<Course> mockCourses = new ArrayList<>();
        
        mockCourses.add(new Course(
            "Java程序设计", 
            "北京大学", 
            "李老师", 
            "12.5万人在学", 
            "4.8分", 
            "https://www.icourse163.org/course/PKU-1002534003", 
            "计算机", 
            "本课程介绍Java编程语言的基础知识和面向对象编程思想"
        ));
        
        mockCourses.add(new Course(
            "Python数据分析", 
            "清华大学", 
            "王老师", 
            "8.3万人在学", 
            "4.7分", 
            "https://www.icourse163.org/course/TSINGHUA-1002534004", 
            "计算机", 
            "学习使用Python进行数据分析的基础知识和实践技能"
        ));
        
        mockCourses.add(new Course(
            "数据结构与算法", 
            "浙江大学", 
            "张老师", 
            "15.2万人在学", 
            "4.9分", 
            "https://www.icourse163.org/course/ZJU-1002534005", 
            "计算机", 
            "深入理解数据结构和算法设计的基本原理"
        ));
        
        mockCourses.add(new Course(
            "机器学习基础", 
            "南京大学", 
            "刘老师", 
            "6.8万人在学", 
            "4.6分", 
            "https://www.icourse163.org/course/NJU-1002534006", 
            "计算机", 
            "介绍机器学习的基本概念、算法和应用"
        ));
        
        mockCourses.add(new Course(
            "Web前端开发", 
            "复旦大学", 
            "陈老师", 
            "9.1万人在学", 
            "4.8分", 
            "https://www.icourse163.org/course/FUDAN-1002534007", 
            "计算机", 
            "学习HTML、CSS、JavaScript等前端开发技术"
        ));
        
        mockCourses.add(new Course(
            "数据库系统原理", 
            "上海交通大学", 
            "赵老师", 
            "7.5万人在学", 
            "4.7分", 
            "https://www.icourse163.org/course/SJTU-1002534008", 
            "计算机", 
            "深入理解数据库系统的设计原理和实现技术"
        ));
        
        mockCourses.add(new Course(
            "人工智能导论", 
            "中国科学技术大学", 
            "孙老师", 
            "11.3万人在学", 
            "4.9分", 
            "https://www.icourse163.org/course/USTC-1002534009", 
            "计算机", 
            "介绍人工智能的基本概念、方法和应用领域"
        ));
        
        mockCourses.add(new Course(
            "计算机网络", 
            "华中科技大学", 
            "周老师", 
            "5.9万人在学", 
            "4.6分", 
            "https://www.icourse163.org/course/HUST-1002534010", 
            "计算机", 
            "学习计算机网络的基本原理和协议体系"
        ));
        
        int successCount = 0;
        int skipCount = 0;
        
        List<Course> toAdd = new ArrayList<>();
        for (Course course : mockCourses) {
            if (!courseDAO.existsByTitle(course.getTitle())) {
                toAdd.add(course);
                successCount++;
                System.out.println("模拟爬取：" + course.getTitle());
            } else {
                skipCount++;
            }
        }
        
        if (successCount > 0) {
            courseDAO.batchAddCourses(toAdd);
            System.out.println("\n=== 模拟爬取结果 ===");
            System.out.println("成功模拟爬取并导入 " + successCount + " 条课程数据");
            System.out.println("跳过 " + skipCount + " 条数据（重复）");
        } else {
            System.out.println("没有新的课程数据可导入");
        }
    }
}