# Stage 1: build the jar
FROM maven:3.9-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package

# Stage 2: run it
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/game-solver-jar-with-dependencies.jar app.jar
CMD ["java", "-jar", "app.jar"]