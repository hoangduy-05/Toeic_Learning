# Bước 1: Build ứng dụng (Sử dụng Maven và Java 17)
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copy file cấu hình maven và mã nguồn vào container
COPY pom.xml .
COPY src ./src

# Chạy lệnh build ra file .jar (bỏ qua bước test để deploy nhanh hơn)
RUN mvn clean package -DskipTests

# Bước 2: Chạy ứng dụng (Chỉ sử dụng JRE để môi trường chạy nhẹ nhất)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy file .jar đã được build từ Bước 1 sang
COPY --from=build /app/target/*.jar app.jar

# Mở port 8080 (mặc định của Spring Boot)
EXPOSE 8080

# Lệnh khởi chạy Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]