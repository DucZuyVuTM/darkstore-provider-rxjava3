FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
COPY supplier-service/pom.xml supplier-service/
COPY supplier-service/src supplier-service/src
RUN --mount=type=cache,target=/root/.m2 \
    mvn -f supplier-service/pom.xml clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/supplier-service/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]
