package com.taskmanager;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<Task> getTasks() {
        return repository.findAll();
    }

    public Task createTask(String title) {
        return repository.save(title);
    }

    public Task updateTask(Long id, String title) {
        return repository.update(id, title);
    }

    public void deleteTask(Long id) {
        repository.delete(id);
    }
}
