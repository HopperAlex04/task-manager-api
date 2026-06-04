package com.taskmanager.controller;

import static com.taskmanager.support.TaskTestFixtures.DEFAULT_TITLE;
import static com.taskmanager.support.TaskTestFixtures.UPDATED_TITLE;
import static com.taskmanager.support.TaskTestFixtures.task;
import static com.taskmanager.support.TaskTestFixtures.taskJson;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.taskmanager.Task;
import com.taskmanager.TaskController;
import com.taskmanager.TaskService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService service;

    @Test
    void getTasks_returnsAllTasksAsJson() throws Exception {
        when(service.getTasks()).thenReturn(List.of(task(1L, DEFAULT_TITLE)));

        mockMvc
            .perform(get("/tasks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].title").value(DEFAULT_TITLE));
    }

    @Test
    void createTask_returnsCreatedTaskAsJson() throws Exception {
        when(service.createTask(DEFAULT_TITLE)).thenReturn(task(1L, DEFAULT_TITLE));

        mockMvc
            .perform(
                post("/tasks")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(taskJson(DEFAULT_TITLE))
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.title").value(DEFAULT_TITLE));

        verify(service).createTask(DEFAULT_TITLE);
    }

    @Test
    void updateTask_returnsUpdatedTaskAsJson() throws Exception {
        when(service.updateTask(eq(2L), eq(UPDATED_TITLE))).thenReturn(task(2L, UPDATED_TITLE));

        mockMvc
            .perform(
                put("/tasks/2")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(taskJson(UPDATED_TITLE))
            )
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(2))
            .andExpect(jsonPath("$.title").value(UPDATED_TITLE));

        verify(service).updateTask(2L, UPDATED_TITLE);
    }

    @Test
    void deleteTask_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/tasks/3")).andExpect(status().isOk());

        verify(service).deleteTask(3L);
    }
}
