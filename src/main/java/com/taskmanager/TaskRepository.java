package com.taskmanager;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();
    private long currentId = 1;

    public List<Task> findAll() {
        return tasks;
    }

    public Task save(String title) {
        Task task = new Task(currentId++, title);
        tasks.add(task);
        return task;
    }
}
