# Stage 1: Build
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy parent pom
COPY pom.xml .

# Copy ALL module poms (parent needs them)
COPY eureka-server/pom.xml eureka-server/
COPY api-gateway/pom.xml api-gateway/
COPY job-service/pom.xml job-service/
COPY application-service/pom.xml application-service/
COPY notification-service/pom.xml notification-service/

# Copy only eureka-server source
COPY eureka-server/src eureka-server/src

# Build only eureka-server
RUN mvn clean package -pl eureka-server -am -DskipTests

# Stage 2: Run
FROM amazoncorretto:17-alpine
WORKDIR /app
COPY --from=builder /app/eureka-server/target/*.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]