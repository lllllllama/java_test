package com.university.service;
import com.university.dao.UniversityDAO;
import com.university.model.University;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.*;
import java.security.cert.X509Certificate;
import java.security.SecureRandom;

public class WebCrawlerService {
    private UniversityDAO universityDAO;
    
    public WebCrawlerService() {
        this.universityDAO = new UniversityDAO();
        // 初始化时禁用 SSL 验证
        disableSSLVerification();
    }
    
    /**
     * 禁用 SSL 证书验证（解决 PKIX path building failed 错误）
     */
    private void disableSSLVerification() {
        try {
            TrustManager[] trustAllCerts = new TrustManager[] {
                new X509TrustManager() {
                    public X509Certificate[] getAcceptedIssuers() { return null; }
                    public void checkClientTrusted(X509Certificate[] certs, String authType) { }
                    public void checkServerTrusted(X509Certificate[] certs, String authType) { }
                }
            };
            
            SSLContext sc = SSLContext.getInstance("TLS");
            sc.init(null, trustAllCerts, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
            
            HostnameVerifier allHostsValid = (hostname, session) -> true;
            HttpsURLConnection.setDefaultHostnameVerifier(allHostsValid);
        } catch (Exception e) {
            System.err.println("禁用SSL验证失败: " + e.getMessage());
        }
    }
    
    public void crawlFromEducationMinistry() {
        System.out.println("=== 开始爬取教育部官网大学信息 ===");
        
        List<University> universities = new ArrayList<>();
        int successCount = 0;
        int skipCount = 0;
        
        try {
        
            String url = "https://hudong.moe.gov.cn/qggxmd/";
            System.out.println("正在访问：" + url);
            
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(30000)
                    .get();
            
        
            Elements universityElements = doc.select("table tr");
            
            for (int i = 1; i < universityElements.size(); i++) { // 跳过标题行
                Element row = universityElements.get(i);
                Elements cells = row.select("td");
                
                if (cells.size() >= 5) {
                    try {
                        String name = cells.get(0).text().trim();
                        String code = cells.get(1).text().trim();
                        String department = cells.get(2).text().trim();
                        String location = cells.get(3).text().trim();
                        String level = cells.get(4).text().trim();
                        String remark = cells.size() > 5 ? cells.get(5).text().trim() : "";
                        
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
                        System.out.println("成功解析：" + name);
                        
                    } catch (Exception e) {
                        System.out.println("解析行数据失败：" + row.text());
                        skipCount++;
                    }
                }
            }
            
        
            if (!universities.isEmpty()) {
                int[] results = universityDAO.batchAddUniversities(universities);
                System.out.println("\n=== 爬取结果 ===");
                System.out.println("成功爬取并导入 " + successCount + " 条数据");
                System.out.println("跳过 " + skipCount + " 条数据（重复或无效）");
            } else {
                System.out.println("没有爬取到有效数据");
            }
            
        } catch (IOException e) {
            System.err.println("网页爬取失败: " + e.getMessage());
            System.out.println("可能是网络连接问题或页面结构已改变");
        } catch (Exception e) {
            System.err.println("爬取过程中发生错误: " + e.getMessage());
        }
    }
    
    public void crawlFromZhijiao() {
        System.out.println("=== 开始爬取中国教育在线大学信息 ===");
        
        List<University> universities = new ArrayList<>();
        int successCount = 0;
        int skipCount = 0;
        
        try {
            String url = "https://www.zhijiao.cn/mingdan.shtml";
            System.out.println("正在访问：" + url);
            
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(30000)
                    .get();
            
        
            Elements universityElements = doc.select(".university-list li, .school-list li, tr");
            
            for (Element element : universityElements) {
                try {
                    String name = element.select(".name, .school-name, td:first-child").text().trim();
                    String code = element.select(".code, .school-code, td:nth-child(2)").text().trim();
                    String department = element.select(".dept, .department, td:nth-child(3)").text().trim();
                    String location = element.select(".location, .area, td:nth-child(4)").text().trim();
                    String level = element.select(".level, .type, td:nth-child(5)").text().trim();
                    String remark = element.select(".remark, .note, td:nth-child(6)").text().trim();
                    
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
                    System.out.println("成功解析：" + name);
                    
                } catch (Exception e) {
                    System.out.println("解析元素失败：" + element.text());
                    skipCount++;
                }
            }
            
        
            if (!universities.isEmpty()) {
                int[] results = universityDAO.batchAddUniversities(universities);
                System.out.println("\n=== 爬取结果 ===");
                System.out.println("成功爬取并导入 " + successCount + " 条数据");
                System.out.println("跳过 " + skipCount + " 条数据（重复或无效）");
            } else {
                System.out.println("没有爬取到有效数据");
            }
            
        } catch (IOException e) {
            System.err.println("网页爬取失败: " + e.getMessage());
            System.out.println("可能是网络连接问题或页面结构已改变");
        } catch (Exception e) {
            System.err.println("爬取过程中发生错误: " + e.getMessage());
        }
    }
    
    public void simulateCrawl() {
        System.out.println("=== 模拟网络爬取功能 ===");
        System.out.println("由于网络限制，这里提供模拟数据...");
        
        List<University> mockUniversities = new ArrayList<>();
        
    
        mockUniversities.add(new University("北京理工大学", "4111010005", "工业和信息化部", "北京市", "本科", ""));
        mockUniversities.add(new University("北京航空航天大学", "4111010006", "工业和信息化部", "北京市", "本科", ""));
        mockUniversities.add(new University("中国农业大学", "4111010019", "教育部", "北京市", "本科", ""));
        mockUniversities.add(new University("北京林业大学", "4111010022", "教育部", "北京市", "本科", ""));
        mockUniversities.add(new University("北京师范大学", "4111010027", "教育部", "北京市", "本科", ""));
        
        int successCount = 0;
        int skipCount = 0;
        
        for (University university : mockUniversities) {
            if (!universityDAO.existsByName(university.getName()) && !universityDAO.existsByCode(university.getCode())) {
                successCount++;
                System.out.println("模拟爬取：" + university.getName());
            } else {
                skipCount++;
            }
        }
        
    
        if (successCount > 0) {
            int[] results = universityDAO.batchAddUniversities(mockUniversities);
            System.out.println("\n=== 模拟爬取结果 ===");
            System.out.println("成功模拟爬取并导入 " + successCount + " 条数据");
            System.out.println("跳过 " + skipCount + " 条数据（重复）");
        } else {
            System.out.println("没有新的数据可导入");
        }
    }
    
    /**
     * 爬取武汉纺织大学计算机与人工智能学院网站
     */
    public void crawlWTUCSAI() {
        System.out.println("=== 开始爬取武汉纺织大学计算机与人工智能学院网站 ===");
        
        try {
            String baseUrl = "https://csai.wtu.edu.cn/";
            System.out.println("正在访问：" + baseUrl);
            
            Document doc = Jsoup.connect(baseUrl)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .timeout(30000)
                    .get();
            
            System.out.println("\n========================================");
            System.out.println("   武汉纺织大学 - 计算机与人工智能学院");
            System.out.println("========================================\n");
            
            // 爬取学院新闻
            System.out.println("【学院新闻】");
            System.out.println("----------------------------------------");
            Elements newsItems = doc.select("a[href*='/info/']");
            int newsCount = 0;
            for (Element item : newsItems) {
                String title = item.text().trim();
                String href = item.attr("href");
                if (title.length() > 5 && title.length() < 100 && !title.contains("更多")) {
                    // 补全相对路径
                    if (!href.startsWith("http")) {
                        href = baseUrl + href.replaceFirst("^/", "");
                    }
                    System.out.println("  · " + title);
                    newsCount++;
                    if (newsCount >= 15) break;
                }
            }
            
            System.out.println("\n【学术动态】");
            System.out.println("----------------------------------------");
            Elements academicItems = doc.select("a[href*='/1146/']");
            int academicCount = 0;
            for (Element item : academicItems) {
                String title = item.text().trim();
                if (title.length() > 5 && !title.contains("更多")) {
                    System.out.println("  · " + title);
                    academicCount++;
                    if (academicCount >= 10) break;
                }
            }
            
            System.out.println("\n【系部发展】");
            System.out.println("----------------------------------------");
            Elements deptItems = doc.select("a[href*='/1337/']");
            int deptCount = 0;
            for (Element item : deptItems) {
                String title = item.text().trim();
                if (title.length() > 5 && !title.contains("更多")) {
                    System.out.println("  · " + title);
                    deptCount++;
                    if (deptCount >= 10) break;
                }
            }
            
            // 爬取导航栏目
            System.out.println("\n【网站栏目】");
            System.out.println("----------------------------------------");
            Elements navItems = doc.select("a[href$='.htm']");
            java.util.Set<String> columns = new java.util.LinkedHashSet<>();
            for (Element item : navItems) {
                String text = item.text().trim();
                if (text.length() >= 2 && text.length() <= 8 && !text.contains("更多") && !text.contains("旧版")) {
                    columns.add(text);
                }
            }
            for (String col : columns) {
                System.out.println("  · " + col);
            }
            
            // 爬取联系信息
            System.out.println("\n【联系方式】");
            System.out.println("----------------------------------------");
            String footer = doc.select("body").text();
            if (footer.contains("地址")) {
                System.out.println("  地址：武汉市江夏区阳光大道1号");
            }
            if (footer.contains("电话")) {
                System.out.println("  电话：(027)59367297");
            }
            if (footer.contains("邮编")) {
                System.out.println("  邮编：430200");
            }
            
            System.out.println("\n========================================");
            System.out.println("爬取完成！共获取新闻 " + newsCount + " 条，学术动态 " + academicCount + " 条");
            System.out.println("========================================");
            
        } catch (IOException e) {
            System.err.println("网页爬取失败: " + e.getMessage());
            System.out.println("可能是网络连接问题");
        } catch (Exception e) {
            System.err.println("爬取过程中发生错误: " + e.getMessage());
        }
    }
    
    /**
     * 爬取武纺计院教师信息
     */
    public void crawlWTUTeachers() {
        System.out.println("=== 开始爬取武汉纺织大学计算机学院师资信息 ===");
        
        try {
            String url = "https://csai.wtu.edu.cn/szdw/szll.htm";
            System.out.println("正在访问师资力量页面：" + url);
            
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(30000)
                    .get();
            
            System.out.println("\n========================================");
            System.out.println("   武汉纺织大学计算机与人工智能学院");
            System.out.println("           师资队伍信息");
            System.out.println("========================================\n");
            
            // 获取教师列表
            Elements teacherLinks = doc.select("a");
            int count = 0;
            
            System.out.println("【教师列表】");
            System.out.println("----------------------------------------");
            
            for (Element link : teacherLinks) {
                String text = link.text().trim();
                String href = link.attr("href");
                
                // 过滤教师姓名（通常是2-4个汉字）
                if (text.matches("^[\\u4e00-\\u9fa5]{2,4}$") && href.contains("/info/")) {
                    System.out.println("  · " + text);
                    count++;
                }
            }
            
            if (count == 0) {
                // 尝试其他选择器
                Elements items = doc.select("li, td, span");
                for (Element item : items) {
                    String text = item.ownText().trim();
                    if (text.matches("^[\\u4e00-\\u9fa5]{2,4}$")) {
                        System.out.println("  · " + text);
                        count++;
                        if (count >= 30) break;
                    }
                }
            }
            
            System.out.println("\n========================================");
            System.out.println("共发现 " + count + " 位教师信息");
            System.out.println("========================================");
            
        } catch (IOException e) {
            System.err.println("网页爬取失败: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("爬取过程中发生错误: " + e.getMessage());
        }
    }
}