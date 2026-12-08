package com.example.tasks;

import com.example.tasks.model.*;
import com.example.tasks.repository.TaskRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TaskApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaskApplication.class, args);
    }

    @Bean
    CommandLineRunner sampleData(TaskRepository repo) {
        return args -> {
            if (repo.count() > 0) return;
            repo.save(new Task("Set up Git repository", "Create main and feature branches", Priority.HIGH, Status.COMPLETED, LocalDate.now()));
            repo.save(new Task("Create Jenkins pipeline", "Build and test on every push", Priority.MEDIUM, Status.IN_PROGRESS, LocalDate.now().plusDays(3)));
            repo.save(new Task("Write Dockerfile", "Multi-stage build", Priority.LOW, Status.PENDING, LocalDate.now().plusDays(7)));
        };
    }
}
