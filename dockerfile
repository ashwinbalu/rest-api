# Multi-stage Dockerfile to build and run the Spring Boot app

# 1) Build stage: uses Maven with Temurin JDK 21 (matches pom.xml <java.version>)
FROM maven:3.9-eclipse-temurin-21 AS build

# Set workdir and copy project files
WORKDIR /workspace

# Copy only pom.xml first to leverage Docker layer caching for dependencies
COPY pom.xml .

# Pre-download dependencies (no source yet)
RUN mvn -B -e -ntp dependency:go-offline

# Copy the rest of the source
COPY src ./src

# Build the application (skip tests for faster image build; adjust as needed)
RUN mvn -B -e -ntp package -DskipTests

# 2) Runtime stage: lightweight JRE image (use Debian-based multi-arch tag for Apple Silicon compatibility)
FROM eclipse-temurin:21-jre

# Create a non-root user for better security (Debian/Ubuntu)
RUN groupadd -r spring && useradd -r -g spring spring

WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /workspace/target/*.jar app.jar

# Ensure app files are owned by the non-root user, then switch user
RUN chown -R spring:spring /app
USER spring:spring

# Expose Spring Boot default port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
