package com.example.tasks.service;

import com.example.tasks.exception.TaskNotFoundException;
import com.example.tasks.model.*;
import com.example.tasks.repository.TaskRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository repo;

    public TaskService(TaskRepository repo) { this.repo = repo; }

    public List<Task> search(String q, Status status) {
        return status == null ? repo.findByTitleContainingIgnoreCase(q)
                : repo.findByTitleContainingIgnoreCaseAndStatus(q, status);
    }
    public long total() { return repo.count(); }
    public long count(Status status) { return repo.countByStatus(status); }
    public Task get(Long id) {
        return repo.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }
    public void create(Task task) { repo.save(task); }
    public void update(Long id, Task form) {
        Task task = get(id);
        task.setTitle(form.getTitle());
        task.setDescription(form.getDescription());
        task.setPriority(form.getPriority());
        task.setStatus(form.getStatus());
        task.setDueDate(form.getDueDate());
        repo.save(task);
    }
    public void changeStatus(Long id, Status status) {
        Task task = get(id);
        task.setStatus(status);
        repo.save(task);
    }
    public void delete(Long id) { repo.delete(get(id)); }
}
