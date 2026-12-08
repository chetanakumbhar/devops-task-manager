package com.example.tasks.repository;

import com.example.tasks.model.*;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByTitleContainingIgnoreCase(String title);
    List<Task> findByTitleContainingIgnoreCaseAndStatus(String title, Status status);
    long countByStatus(Status status);
}
