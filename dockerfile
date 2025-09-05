# -------- Stage 1: Build the Spring Boot application --------
FROM maven:3.8.4-openjdk-17 AS build

# Set working directory in the container
WORKDIR /app

# Copy pom.xml and download dependencies first (cache optimize)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code and build application
COPY src ./src
RUN mvn clean package -DskipTests

# -------- Stage 2: Run the Spring Boot application --------
FROM openjdk:17-jdk-slim


# Set working directory
WORKDIR /app

# Copy the built JAR file from build stage
COPY --from=build /app/target/todoapp-0.0.1-SNAPSHOT.jar app.jar

# Expose Spring Boot port
EXPOSE 9008

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
