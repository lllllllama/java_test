@echo off
chcp 65001 >nul
echo ========================================
echo   Windows Java环境自动配置脚本
echo ========================================

echo.
echo 🔍 检查当前环境...
echo.

REM 检查Java
java -version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Java已安装
    java -version
) else (
    echo ❌ Java未安装
    echo 📥 正在下载OpenJDK 8...
    echo 请访问以下链接手动下载：
    echo https://adoptium.net/temurin/releases?version=8
    echo.
    echo 或者使用包管理器：
    echo Chocolatey: choco install openjdk --version=8
    echo Scoop: scoop install openjdk8
)

echo.

REM 检查Maven
mvn -version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Maven已安装
    mvn -version
) else (
    echo ❌ Maven未安装
    echo 📥 正在下载Apache Maven...
    echo 请访问以下链接手动下载：
    echo https://maven.apache.org/download.cgi
    echo.
    echo 或者使用包管理器：
    echo Chocolatey: choco install maven
    echo Scoop: scoop install maven
)

echo.

REM 检查MySQL
mysql --version >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ MySQL已安装
    mysql --version
) else (
    echo ❌ MySQL未安装
    echo 📥 正在下载MySQL...
    echo 请访问以下链接手动下载：
    echo https://dev.mysql.com/downloads/installer/
    echo.
    echo 或者使用包管理器：
    echo Chocolatey: choco install mysql
    echo Scoop: scoop install mysql
)

echo.
echo ========================================
echo   环境检查完成
echo ========================================
echo.
echo 📝 下一步操作：
echo 1. 安装缺失的组件
echo 2. 配置环境变量
echo 3. 安装MySQL并创建数据库
echo 4. 运行Java项目
echo.
echo 📖 详细配置请参考Windows环境配置指南.md
pause