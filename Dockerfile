# Use Java 23 JDK (matches your compiled JAR)
FROM eclipse-temurin:23-jdk

# Set working directory
WORKDIR /app

# Copy your Spring Boot JAR (update name if different)
COPY target/project-0.0.1-SNAPSHOT.jar app.jar

# Expose port
EXPOSE 8080

# Start application
ENTRYPOINT ["java", "-jar", "app.jar"]
