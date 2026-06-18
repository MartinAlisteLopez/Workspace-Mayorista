FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE ${PORT}
ENTRYPOINT ["java", "-Xmx256m", "-Xms128m", "-jar", "app.jar"]