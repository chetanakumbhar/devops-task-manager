package com.example.tasks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.tasks.exception.TaskNotFoundException;
import com.example.tasks.repository.TaskRepository;
import com.example.tasks.service.TaskService;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class TaskServiceTest {
    @Test
    void missingTaskThrows() {
        TaskRepository repo = mock(TaskRepository.class);
        when(repo.findById(9L)).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class, () -> new TaskService(repo).get(9L));
    }
}
