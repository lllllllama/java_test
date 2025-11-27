@echo off
chcp 65001 >nul
echo ========================================
echo   中国大学信息管理系统 - Windows运行脚本
echo ========================================

echo.
echo 🔍 检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Java未安装，请先运行setup_windows.bat
    pause
    exit /b 1
)

echo ✅ Java环境检查通过
echo.

echo 🔍 检查Maven环境...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Maven未安装，请先运行setup_windows.bat
    pause
    exit /b 1
)

echo ✅ Maven环境检查通过
echo.

echo 📦 正在编译项目...
call mvn clean compile -q
if %errorlevel% neq 0 (
    echo ❌ 项目编译失败
    pause
    exit /b 1
)

echo ✅ 项目编译成功
echo.

echo 🚀 正在启动系统...
echo.
call mvn exec:java -Dexec.mainClass="com.university.controller.UniversityManagementSystem" -q

echo.
echo 系统已退出
pause