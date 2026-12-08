# DevOps Task Manager
Spring Boot task dashboard (Thymeleaf, JPA, in-memory H2) for CI/CD practice.

## Prerequisites
JDK 17 or newer, Maven 3.6.3+, Git. Docker Desktop only for the Docker steps.

## Run locally
    mvn clean package
    java -jar target/devops-task-manager.jar
Open http://localhost:8080. Data resets on restart.

## Maven
    mvn clean
    mvn compile
    mvn test        # coverage report in target/site/jacoco
    mvn package

## Docker
    docker build -t devops-task-manager .
    docker compose up --build

## Architecture
Browser -> Controller -> Service -> Repository -> H2

## Folders
    src/main/java/com/example/tasks   controller, service, repository, model, exception
    src/main/resources                templates, static, application.properties
    src/test/java                     JUnit 5 and Mockito tests
