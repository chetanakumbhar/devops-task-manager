package com.example.tasks.controller;

import com.example.tasks.model.*;
import com.example.tasks.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) { this.service = service; }

    @InitBinder("task")
    void protect(WebDataBinder binder) { binder.setDisallowedFields("id", "createdDate"); }

    @GetMapping("/")
    public String index(@RequestParam(defaultValue = "") String q,
                        @RequestParam(required = false) Status status, Model model) {
        model.addAttribute("tasks", service.search(q, status));
        model.addAttribute("q", q);
        model.addAttribute("selected", status);
        model.addAttribute("statuses", Status.values());
        model.addAttribute("total", service.total());
        model.addAttribute("completed", service.count(Status.COMPLETED));
        model.addAttribute("pending", service.count(Status.PENDING));
        model.addAttribute("progress", service.count(Status.IN_PROGRESS));
        return "index";
    }

    @GetMapping("/tasks/new")
    public String addForm(Model model) { return form(new Task(), "/tasks", model); }

    @GetMapping("/tasks/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        return form(service.get(id), "/tasks/" + id, model);
    }

    @PostMapping("/tasks")
    public String create(@Valid @ModelAttribute("task") Task task, BindingResult result, Model model) {
        if (result.hasErrors()) return form(task, "/tasks", model);
        service.create(task);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}")
    public String update(@PathVariable("id") Long taskId, @Valid @ModelAttribute("task") Task task,
                         BindingResult result, Model model) {
        if (result.hasErrors()) return form(task, "/tasks/" + taskId, model);
        service.update(taskId, task);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/status")
    public String status(@PathVariable Long id, @RequestParam Status status) {
        service.changeStatus(id, status);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/";
    }

    private String form(Task task, String action, Model model) {
        model.addAttribute("task", task);
        model.addAttribute("action", action);
        model.addAttribute("statuses", Status.values());
        model.addAttribute("priorities", Priority.values());
        return "form";
    }
}
