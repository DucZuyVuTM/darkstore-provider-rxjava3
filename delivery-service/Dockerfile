FROM maven:3.9.9-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
COPY delivery-service/pom.xml delivery-service/
COPY delivery-service/src delivery-service/src
RUN --mount=type=cache,target=/root/.m2 \
    mvn -f delivery-service/pom.xml clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/delivery-service/target/*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
