package com.app.todoapp.controller;

import org.springframework.ui.Model; // ✓ RIGHT IMPORT
import com.app.todoapp.models.Task;
import com.app.todoapp.services.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
//In Java web development (specifically when using frameworks like Spring MVC), the Model object acts as a bridge or a container that carries data from your backend controller to your frontend view (like an HTML page, Thymeleaf template, or JSP).
    @GetMapping
    public String getTasks(Model model){
        List<Task> tasks = taskService.getAllTasks();
        model.addAttribute("tasks",tasks);
//        Think of the Model as a blank clipboard that the framework hands to your method. Your job in the method is to fetch data (like a list of tasks from a database) and write it down on that clipboard using key-value pairs
        return "tasks";
//        this return tasks is a template (html file ) returning as string
    }

    @PostMapping
    public String createTask(@RequestParam String title){
        taskService.createTask(title);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return "redirect:/tasks";
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        taskService.toggleTask(id);
        return "redirect:/tasks";
    }
}
