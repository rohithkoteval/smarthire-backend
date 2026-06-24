# Stage 1: Build
FROM maven:3.9.6-eclipse-temurin-17 AS builder
WORKDIR /app

# Copy parent pom
COPY pom.xml .

# Copy ALL module poms
COPY eureka-server/pom.xml eureka-server/
COPY api-gateway/pom.xml api-gateway/
COPY job-service/pom.xml job-service/
COPY application-service/pom.xml application-service/
COPY notification-service/pom.xml notification-service/

# Copy only job-service source
COPY job-service/src job-service/src

# Build only job-service (-am builds also dependencies)
RUN mvn clean package -pl job-service -am -DskipTests

# Stage 2: Run
FROM amazoncorretto:17-alpine
WORKDIR /app
COPY --from=builder /app/job-service/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]