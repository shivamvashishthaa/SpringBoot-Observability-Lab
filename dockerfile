# Build stage: Maven + JDK
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY ./src ./src
COPY ./logs ./logs
RUN mvn clean package -DskipTests

# Run stage: sirf JRE 
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*jar app.jar
COPY --from=build /app/logs ./logs
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
