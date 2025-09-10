# Backend Dockerfile
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copy and build the app
COPY . /app
RUN ./mvnw clean package -DskipTests || mvn clean package -DskipTests

# Expose port
EXPOSE 8080

# Run the Spring Boot app
CMD ["java", "-jar", "target/notifications-0.0.1-SNAPSHOT.jar"]
