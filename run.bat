@echo off
chcp 65001 >nul
echo ========================================
echo   中国大学信息管理系统 - 编译运行脚本
echo ========================================

REM 检查Java环境
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误：未找到Java环境，请安装JDK 1.8或更高版本
    pause
    exit /b 1
)

REM 检查Maven环境
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ 错误：未找到Maven环境，请安装Maven 3.6或更高版本
    pause
    exit /b 1
)

echo ✅ 环境检查通过
echo.

REM 编译项目
echo 📦 正在编译项目...
call mvn clean compile -q
if %errorlevel% neq 0 (
    echo ❌ 项目编译失败
    pause
    exit /b 1
)

echo ✅ 项目编译成功
echo.

REM 运行项目
echo 🚀 正在启动系统...
echo.

call mvn exec:java -Dexec.mainClass="com.university.controller.UniversityManagementSystem" -q

pause