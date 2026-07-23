package com.app.todoapp.services;

import com.app.todoapp.models.Task;
import com.app.todoapp.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
//class TaskRepository is for performing and interacting with database perform crud operations so to do that here we will create object of it
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
    return taskRepository.findAll();
//    like we are only able to use this findAll only because we have TaskRepository which is extended to Jpa Repository which let us do this operations
    }

    public void createTask(String title) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
        // The save method is only for inserting new rows or updating existing ones.
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
//        taskRepository.save(); //you do not need to call a save method after calling deleteById
    }

    public void toggleTask(Long id) {
    Task task = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid task id"));
    task.setCompleted(!task.isCompleted());
    taskRepository.save(task);
    }
}
