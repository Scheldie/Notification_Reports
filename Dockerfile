FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

COPY target/Notification-*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]