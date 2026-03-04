# Use the official OpenJDK image as a parent image
FROM openjdk:11-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the Gradle files and build the application
COPY build.gradle settings.gradle ./
COPY gradle ./gradle/
COPY src ./src/

# Execute the Gradle build
RUN ./gradlew build --no-daemon

# Specify the command to run your application
CMD ["java", "-jar", "build/libs/your-app-name.jar"]