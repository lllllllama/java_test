@echo off
chcp 65001 >nul
echo ========================================
echo   数据库配置脚本
echo ========================================

echo.
echo 🔧 配置MySQL数据库...
echo.

REM 设置数据库连接参数
set DB_NAME=university_management
set DB_USER=javauser
set DB_PASS=password

echo 📝 数据库配置信息：
echo   数据库名: %DB_NAME%
echo   用户名: %DB_USER%
echo   密码: %DB_PASS%
echo.

echo 📥 请在MySQL Workbench中执行以下SQL：
echo.
echo CREATE DATABASE IF NOT EXISTS %DB_NAME% CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
echo CREATE USER IF NOT EXISTS '%DB_USER%'@'localhost' IDENTIFIED BY '%DB_PASS%';
echo GRANT ALL PRIVILEGES ON %DB_NAME%.* TO '%DB_USER%'@'localhost';
echo FLUSH PRIVILEGES;
echo.

echo 📥 或者使用命令行：
echo mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS %DB_NAME% CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci; CREATE USER IF NOT EXISTS '%DB_USER%'@'localhost' IDENTIFIED BY '%DB_PASS%'; GRANT ALL PRIVILEGES ON %DB_NAME%.* TO '%DB_USER%'@'localhost'; FLUSH PRIVILEGES;"
echo.

echo 📥 导入项目数据：
echo mysql -u %DB_USER% -p%DB_PASS% %DB_NAME% < database.sql
echo mysql -u %DB_USER% -p%DB_PASS% %DB_NAME% < database_update.sql
echo.

echo ✅ 数据库配置完成！
echo.
echo 🎯 现在可以运行Java项目了
pause