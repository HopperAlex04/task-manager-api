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

    public Task update(Long id, String title) {
        Task task = findById(id);
        task.setTitle(title);
        return task;
    }

    public Task findById(Long id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getID() == id) {
                return tasks.get(i);
            }
        }
        return null;
    }

    public void delete(Long id) {
        tasks.removeIf(task -> task.getID() == id);
    }
}
