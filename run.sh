#!/bin/bash

echo "========================================"
echo "  中国大学信息管理系统 - 编译运行脚本"
echo "========================================"

# 检查Java环境
if ! command -v java &> /dev/null; then
    echo "❌ 错误：未找到Java环境，请安装JDK 1.8或更高版本"
    exit 1
fi

# 检查Maven环境
if ! command -v mvn &> /dev/null; then
    echo "❌ 错误：未找到Maven环境，请安装Maven 3.6或更高版本"
    exit 1
fi

echo "✅ 环境检查通过"
echo ""

# 编译项目
echo "📦 正在编译项目..."
mvn clean compile -q
if [ $? -eq 0 ]; then
    echo "✅ 项目编译成功"
else
    echo "❌ 项目编译失败"
    exit 1
fi

echo ""
echo "🚀 正在启动系统..."
echo ""

# 运行项目
mvn exec:java -Dexec.mainClass="com.university.controller.UniversityManagementSystem" -q