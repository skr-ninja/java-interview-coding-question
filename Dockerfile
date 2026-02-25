# Stage 1: Builder (build the JAR)
FROM eclipse-temurin:21-jdk-alpine AS builder

# Set working directory
WORKDIR /app

# Copy Gradle wrapper and build files first (for better layer caching)
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle settings.gradle ./

# Download dependencies (cached if build.gradle unchanged)
RUN ./gradlew dependencies --no-daemon

# Copy source code
COPY src ./src

# Build the JAR (skip tests for faster builds; remove -x test if tests are required)
RUN ./gradlew build -x test --no-daemon

# Stage 2: Runtime (lightweight image)
FROM eclipse-temurin:21-jre-alpine

# Set working directory
WORKDIR /app

# Create a non-root user for security
RUN addgroup -g 1001 appgroup && \
    adduser -S -u 1001 -G appgroup appuser
USER appuser

# Copy the built JAR from builder stage
COPY --from=builder /app/build/libs/authentication-service*.jar app.jar

# Expose the default Spring Boot port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]