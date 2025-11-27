#!/bin/bash

echo "========================================"
echo "  数据库配置脚本"
echo "========================================"

# 数据库配置
DB_NAME="university_management"
DB_USER="javauser"
DB_PASS="password"

echo "🔧 配置MySQL数据库..."
echo

# 启动MySQL服务
sudo systemctl start mysql 2>/dev/null

# 创建数据库和用户
sudo mysql -u root << EOF
CREATE DATABASE IF NOT EXISTS $DB_NAME CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS '$DB_USER'@'localhost' IDENTIFIED BY '$DB_PASS';
GRANT ALL PRIVILEGES ON $DB_NAME.* TO '$DB_USER'@'localhost';
FLUSH PRIVILEGES;
EOF

echo "✅ 数据库配置完成"
echo "   数据库名: $DB_NAME"
echo "   用户名: $DB_USER"
echo "   密码: $DB_PASS"
echo

# 导入项目数据
echo "📥 导入项目数据..."
cd /home/z/my-project/UniversityManagementSystem

mysql -u $DB_USER -p$DB_PASS $DB_NAME < database.sql
mysql -u $DB_USER -p$DB_PASS $DB_NAME < database_update.sql

echo "✅ 数据导入完成"
echo

echo "🎯 数据库配置完成！"
echo "📝 现在可以运行Java项目了"