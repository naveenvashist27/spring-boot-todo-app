package com.app.todoapp.controller;

import com.app.todoapp.models.Task;
import com.app.todoapp.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TaskRepository taskRepository;

    @BeforeEach
    void cleanDatabase() {
        taskRepository.deleteAll();
    }

    @Test
    void listsTasks() throws Exception {
        saveTask("Buy milk", false);

        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"))
                .andExpect(model().attribute("tasks", hasSize(1)))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Buy milk")));
    }

    @Test
    void rootRedirectsToTasks() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tasks"));
    }

    @Test
    void createsTaskAndRedirects() throws Exception {
        mockMvc.perform(post("/tasks").param("title", "  Write tests  "))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/tasks"));

        assertThat(taskRepository.findAll())
                .singleElement()
                .satisfies(task -> {
                    assertThat(task.getTitle()).isEqualTo("Write tests");
                    assertThat(task.isCompleted()).isFalse();
                });
    }

    @Test
    void rejectsBlankTitle() throws Exception {
        mockMvc.perform(post("/tasks").param("title", "   "))
                .andExpect(status().isOk())
                .andExpect(view().name("tasks"))
                .andExpect(model().attributeHasFieldErrors("taskForm", "title"));

        assertThat(taskRepository.count()).isZero();
    }

    @Test
    void rejectsTooLongTitle() throws Exception {
        mockMvc.perform(post("/tasks").param("title", "x".repeat(Task.TITLE_MAX_LENGTH + 1)))
                .andExpect(status().isOk())
                .andExpect(model().attributeHasFieldErrors("taskForm", "title"));

        assertThat(taskRepository.count()).isZero();
    }

    @Test
    void togglesTask() throws Exception {
        Task task = saveTask("Toggle me", false);

        mockMvc.perform(post("/tasks/{id}/toggle", task.getId()))
                .andExpect(redirectedUrl("/tasks"));

        assertThat(taskRepository.findById(task.getId())).get()
                .extracting(Task::isCompleted).isEqualTo(true);
    }

    @Test
    void deletesTask() throws Exception {
        Task task = saveTask("Delete me", true);

        mockMvc.perform(post("/tasks/{id}/delete", task.getId()))
                .andExpect(redirectedUrl("/tasks"));

        assertThat(taskRepository.existsById(task.getId())).isFalse();
    }

    @Test
    void unknownTaskReturnsNotFound() throws Exception {
        mockMvc.perform(post("/tasks/{id}/toggle", 9999))
                .andExpect(status().isNotFound());
    }

    private Task saveTask(String title, boolean completed) {
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(completed);
        return taskRepository.save(task);
    }
}
