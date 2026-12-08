FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B package -DskipTests

FROM eclipse-temurin:17-jre
COPY --from=build /app/target/devops-task-manager.jar /app.jar
USER 1001
EXPOSE 8080
ENTRYPOINT ["java","-Xmx256m","-jar","/app.jar"]
