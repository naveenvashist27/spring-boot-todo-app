package com.app.todoapp.web;

import com.app.todoapp.models.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/** Form backing object for creating a task. */
@Data
public class TaskForm {

    @NotBlank(message = "Task title must not be empty")
    @Size(max = Task.TITLE_MAX_LENGTH, message = "Task title must be at most {max} characters")
    private String title;
}
