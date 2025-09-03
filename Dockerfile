# Use the official OpenJDK image as a base
FROM openjdk:21-jdk-slim

# Set the working directory in the container
WORKDIR /app

# Copy the .jar file from the target folder to the container
COPY target/ez_farms_spring-0.0.1-SNAPSHOT.jar app.jar

# Expose port 8080 to access the Spring Boot application
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
