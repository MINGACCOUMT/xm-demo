# ===== 构建阶段：Maven 编译打包 =====
FROM maven:3.9-eclipse-temurin-8 AS build
WORKDIR /app
# 先拷 pom.xml，利用层缓存下载依赖
COPY pom.xml .
RUN mvn -B -q dependency:go-offline -Dmaven.test.skip=true || true
# 拷源码并打包
COPY src ./src
RUN mvn -B -DskipTests package

# ===== 运行阶段：精简 JRE =====
FROM eclipse-temurin:8-jre
WORKDIR /app
LABEL maintainer="neuedu" \
      description="东软颐养中心 (Spring Boot + Thymeleaf)"

COPY --from=build /app/target/yyzx-0.0.1-SNAPSHOT.jar app.jar

# 数据库连接等通过环境变量覆盖（见 docker-compose.yml）
ENV SPRING_DATASOURCE_URL="jdbc:mysql://localhost:3306/yyzx?useSSL=false&useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true" \
    SPRING_DATASOURCE_USERNAME="root" \
    SPRING_DATASOURCE_PASSWORD="123456" \
    TZ="Asia/Shanghai"

EXPOSE 9999
ENTRYPOINT ["java", "-Duser.timezone=Asia/Shanghai", "-jar", "/app/app.jar"]
