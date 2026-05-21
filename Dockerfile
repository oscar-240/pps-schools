FROM eclipse-temurin:21-jre

WORKDIR /app

# Copy the built JAR
COPY target/*.jar app.jar

EXPOSE 8081

ENV SPRING_PROFILES_ACTIVE=prod

ENTRYPOINT ["java", "-jar", "app.jar"]