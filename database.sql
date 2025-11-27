-- 创建数据库
CREATE DATABASE IF NOT EXISTS university_management CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE university_management;

-- 用户表
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    login_attempts INT DEFAULT 0,
    locked BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 大学信息表
CREATE TABLE IF NOT EXISTS universities (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) UNIQUE NOT NULL COMMENT '学校名称',
    code VARCHAR(50) UNIQUE NOT NULL COMMENT '学校标识码',
    department VARCHAR(255) COMMENT '主管部门',
    location VARCHAR(100) COMMENT '所在地',
    level VARCHAR(100) COMMENT '办学层次',
    remark VARCHAR(255) COMMENT '备注',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name),
    INDEX idx_location (location),
    INDEX idx_level (level),
    INDEX idx_department (department)
);

-- 插入默认管理员用户（密码：admin123）
INSERT INTO users (username, password) VALUES 
('admin', 'admin123'),
('teacher', 'teacher123')
ON DUPLICATE KEY UPDATE username = VALUES(username);

-- 插入一些示例大学数据
INSERT INTO universities (name, code, department, location, level, remark) VALUES 
('北京大学', '4111010001', '教育部', '北京市', '本科', NULL),
('中国人民大学', '4111010002', '教育部', '北京市', '本科', NULL),
('清华大学', '4111010003', '教育部', '北京市', '本科', NULL),
('北京城市学院', '4111011418', '北京市教委', '北京市', '本科', '民办'),
('复旦大学', '4111010246', '教育部', '上海市', '本科', NULL),
('上海交通大学', '4111010248', '教育部', '上海市', '本科', NULL),
('同济大学', '4111010247', '教育部', '上海市', '本科', NULL),
('华东师范大学', '4111010251', '教育部', '上海市', '本科', NULL),
('南京大学', '4111010284', '教育部', '江苏省', '本科', NULL),
('东南大学', '4111010286', '教育部', '江苏省', '本科', NULL),
('浙江大学', '4111010335', '教育部', '浙江省', '本科', NULL),
('中国科学技术大学', '4111010358', '中国科学院', '安徽省', '本科', NULL),
('厦门大学', '4111010384', '教育部', '福建省', '本科', NULL),
('山东大学', '4111010422', '教育部', '山东省', '本科', NULL),
('武汉大学', '4111010486', '教育部', '湖北省', '本科', NULL),
('华中科技大学', '4111010487', '教育部', '湖北省', '本科', NULL),
('中山大学', '4111010558', '教育部', '广东省', '本科', NULL),
('华南理工大学', '4111010561', '教育部', '广东省', '本科', NULL),
('重庆大学', '4111010611', '教育部', '重庆市', '本科', NULL),
('四川大学', '4111010610', '教育部', '四川省', '本科', NULL)
ON DUPLICATE KEY UPDATE name = VALUES(name);