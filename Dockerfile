FROM maven:3.9.5-eclipse-temurin-21 AS build

WORKDIR /app

# Копируем pom.xml и загружаем зависимости
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Копируем исходный код и собираем проект
COPY src ./src
RUN mvn clean package -DskipTests

# Финальный образ
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Копируем собранный JAR из стадии сборки
COPY --from=build /app/target/dilyara-bot-1.0-SNAPSHOT.jar app.jar

# Устанавливаем переменную окружения для токена (можно переопределить)
ENV BOT_TOKEN=""

# Запускаем приложение
ENTRYPOINT ["java", "-jar", "app.jar"]

