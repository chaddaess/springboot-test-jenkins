# Use an official OpenJDK runtime as the base image
FROM eclipse-temurin:17-jdk-jammy

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY target/firstProject-0.0.1-SNAPSHOT.jar app.jar


# Define the command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]