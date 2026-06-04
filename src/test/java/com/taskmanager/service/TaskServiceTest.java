package com.taskmanager.service;

import static com.taskmanager.support.TaskTestFixtures.DEFAULT_TITLE;
import static com.taskmanager.support.TaskTestFixtures.UPDATED_TITLE;
import static com.taskmanager.support.TaskTestFixtures.assertTask;
import static com.taskmanager.support.TaskTestFixtures.task;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.taskmanager.Task;
import com.taskmanager.TaskRepository;
import com.taskmanager.TaskService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void getTasks_delegatesToRepositoryFindAll() {
        List<Task> tasks = List.of(task(1L, DEFAULT_TITLE));
        when(repository.findAll()).thenReturn(tasks);

        assertThat(service.getTasks()).isSameAs(tasks);
        verify(repository).findAll();
    }

    @Test
    void createTask_delegatesToRepositorySave() {
        Task created = task(1L, DEFAULT_TITLE);
        when(repository.save(DEFAULT_TITLE)).thenReturn(created);

        Task result = service.createTask(DEFAULT_TITLE);

        assertTask(result, 1L, DEFAULT_TITLE);
        verify(repository).save(DEFAULT_TITLE);
    }

    @Test
    void updateTask_delegatesToRepositoryUpdate() {
        Task updated = task(2L, UPDATED_TITLE);
        when(repository.update(2L, UPDATED_TITLE)).thenReturn(updated);

        Task result = service.updateTask(2L, UPDATED_TITLE);

        assertTask(result, 2L, UPDATED_TITLE);
        verify(repository).update(2L, UPDATED_TITLE);
    }

    @Test
    void deleteTask_delegatesToRepositoryDelete() {
        service.deleteTask(3L);

        verify(repository).delete(3L);
    }
}
