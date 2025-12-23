# Multi-stage build для оптимизации размера образа
FROM maven:3.9.4-openjdk-17 AS build

# Установка рабочей директории
WORKDIR /app

# Копирование файлов проекта
COPY pom.xml .
COPY src ./src

# Сборка приложения
RUN mvn clean package -DskipTests

# Финальный образ
FROM openjdk:17-jdk-slim

# Установка рабочей директории
WORKDIR /app

# Копирование JAR файла из build stage
COPY --from=build /app/target/library-management-system-*.jar app.jar

# Открытие порта
EXPOSE 8080

# Настройка переменных окружения
ENV JAVA_OPTS="-Xmx512m -Xms256m"
ENV SPRING_PROFILES_ACTIVE=production

# Создание пользователя для безопасности
RUN addgroup --system spring && adduser --system spring --ingroup spring
USER spring:spring

# Команда запуска
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]

# Healthcheck
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1