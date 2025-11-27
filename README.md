# 中国大学信息管理系统

## 项目简介

这是一个基于Java开发的控制台应用程序，用于管理和查询中国大学信息。系统实现了数据采集、存储、查询、统计和导出等核心功能，是Java程序设计强化训练课程的实践项目。

## 功能特性

### 1. 用户认证模块
- 用户登录验证
- 密码修改功能
- 登录失败锁定机制（连续3次失败锁定账户）

### 2. 数据采集模块
- 控制台批量输入
- CSV文件导入
- Excel文件导入
- 网络爬取功能

### 3. 数据查询模块
- 按名称查询（支持模糊匹配）
- 按地区查询
- 按主管部门查询
- 按办学层次查询

### 4. 数据统计模块
- 各地区大学数量统计
- 各办学层次大学数量统计
- 各主管部门大学数量统计
- 综合统计报告

### 5. 数据导出模块
- 导出为CSV格式
- 导出为Excel格式
- 支持导出全部数据或查询结果

### 6. 网络爬取模块
- 爬取教育部官网大学信息
- 爬取中国教育在线大学信息
- 模拟爬取功能（演示用）

## 技术栈

- **开发语言**: Java 8+
- **数据库**: MySQL 5.7+
- **构建工具**: Maven
- **第三方库**:
  - MySQL Connector/J
  - Apache Commons CSV
  - JXL (Java Excel API)
  - Jsoup (网页爬取)
  - Selenium (动态网页爬取)
  - Gson (JSON处理)

## 项目结构

```
UniversityManagementSystem/
├── src/main/java/com/university/
│   ├── controller/           # 控制器层
│   │   └── UniversityManagementSystem.java
│   ├── dao/                 # 数据访问层
│   │   ├── UserDAO.java
│   │   └── UniversityDAO.java
│   ├── model/               # 实体类
│   │   ├── User.java
│   │   └── University.java
│   ├── service/             # 服务层
│   │   ├── UserService.java
│   │   ├── DataCollectionService.java
│   │   ├── DataQueryService.java
│   │   ├── DataStatisticsService.java
│   │   ├── DataExportService.java
│   │   └── WebCrawlerService.java
│   └── util/                # 工具类
│       └── DatabaseUtil.java
├── pom.xml                  # Maven配置文件
└── database.sql            # 数据库脚本
```

## 安装和运行

### 1. 环境要求
- JDK 1.8 或更高版本
- MySQL 5.7 或更高版本
- Maven 3.6 或更高版本

### 2. 数据库配置
1. 创建数据库：
```sql
CREATE DATABASE university_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行数据库脚本：
```bash
mysql -u root -p university_management < database.sql
```

3. 修改数据库连接配置（如果需要）：
编辑 `src/main/java/com/university/util/DatabaseUtil.java` 文件中的连接参数。

### 3. 编译和运行
```bash
# 编译项目
mvn clean compile

# 运行项目
mvn exec:java -Dexec.mainClass="com.university.controller.UniversityManagementSystem"
```

或者直接在IDE中运行 `UniversityManagementSystem.java` 的 `main` 方法。

## 使用说明

### 默认用户账号
- 用户名：admin，密码：admin123
- 用户名：teacher，密码：teacher123

### 主要操作流程

1. **登录系统**：使用默认账号或自定义账号登录
2. **数据采集**：通过控制台输入、文件导入或网络爬取方式添加大学数据
3. **数据查询**：根据不同条件查询大学信息
4. **数据统计**：生成各种统计报告
5. **数据导出**：将数据导出为CSV或Excel文件

## 注意事项

1. **数据库连接**：确保MySQL服务已启动，数据库连接参数正确
2. **文件路径**：导入CSV/Excel文件时，请确保文件路径正确且文件格式符合要求
3. **网络爬取**：网络爬取功能需要稳定的网络连接，部分网站可能有反爬虫机制
4. **字符编码**：系统使用GBK编码处理中文，确保文件编码正确

## 开发说明

### 代码规范
- 遵循Java编码规范
- 使用面向对象设计原则
- 完善的异常处理机制
- 详细的代码注释

### 扩展功能
系统预留了扩展接口，可以方便地添加新功能：
- 高级查询（多条件组合、分页、排序）
- 数据修改删除功能
- 操作日志记录
- 数据备份恢复

## 常见问题

### Q: 登录时提示数据库连接失败
A: 检查MySQL服务是否启动，数据库连接参数是否正确。

### Q: CSV文件导入失败
A: 确保CSV文件格式正确，使用GBK编码，字段分隔符为逗号。

### Q: 网络爬取无数据
A: 可能是网络连接问题或目标网站结构已改变，可以尝试使用模拟爬取功能。

## 联系方式

如有问题或建议，请联系开发团队。

---

**版权声明**：本项目仅用于学习和教学目的，请勿用于商业用途。