# 基础Java镜像
FROM openjdk:17-jdk-slim

# 设置工作目录
WORKDIR /app

# 复制本地JAR文件到容器（替换为你的JAR文件名）
COPY spring-petclinic-3.5.0-SNAPSHOT.jar spring-petclinic-3.5.0-SNAPSHOT.jar

# 暴露应用端口（与Spring Boot配置的server.port一致，默认8080）
EXPOSE 8080

# 启动命令（支持自定义JVM参数）
ENTRYPOINT ["java", "-jar", "app.jar"]
