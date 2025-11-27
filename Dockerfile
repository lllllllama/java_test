# Java项目Dockerfile
FROM openjdk:8-jdk-alpine

# 设置工作目录
WORKDIR /app

# 安装Maven
RUN apk add --no-cache maven

# 复制项目文件
COPY . .

# 编译项目
RUN mvn clean compile

# 运行项目
CMD ["mvn", "exec:java", "-Dexec.mainClass=com.university.controller.UniversityManagementSystem"]