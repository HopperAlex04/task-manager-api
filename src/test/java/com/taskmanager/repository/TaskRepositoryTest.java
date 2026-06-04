package com.taskmanager.repository;

import static com.taskmanager.support.TaskTestFixtures.DEFAULT_TITLE;
import static com.taskmanager.support.TaskTestFixtures.UPDATED_TITLE;
import static com.taskmanager.support.TaskTestFixtures.assertTask;
import static org.assertj.core.api.Assertions.assertThat;

import com.taskmanager.Task;
import com.taskmanager.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskRepositoryTest {

    private TaskRepository repository;

    @BeforeEach
    void setUp() {
        repository = new TaskRepository();
    }

    @Test
    void findAll_returnsEmptyListWhenNoTasksSaved() {
        assertThat(repository.findAll()).isEmpty();
    }

    @Test
    void save_persistsTaskWithIncrementalId() {
        Task saved = repository.save(DEFAULT_TITLE);

        assertTask(saved, 1L, DEFAULT_TITLE);
        assertThat(repository.findAll()).containsExactly(saved);
    }

    @Test
    void save_assignsUniqueIdsAcrossMultipleSaves() {
        Task first = repository.save("First");
        Task second = repository.save("Second");

        assertTask(first, 1L, "First");
        assertTask(second, 2L, "Second");
        assertThat(repository.findAll()).containsExactly(first, second);
    }

    @Test
    void findById_returnsMatchingTask() {
        Task saved = repository.save(DEFAULT_TITLE);

        assertTask(repository.findById(saved.getID()), saved.getID(), DEFAULT_TITLE);
    }

    @Test
    void findById_returnsNullWhenTaskDoesNotExist() {
        assertThat(repository.findById(99L)).isNull();
    }

    @Test
    void update_changesTitleOfExistingTask() {
        Task saved = repository.save(DEFAULT_TITLE);

        Task updated = repository.update(saved.getID(), UPDATED_TITLE);

        assertTask(updated, saved.getID(), UPDATED_TITLE);
        assertTask(repository.findById(saved.getID()), saved.getID(), UPDATED_TITLE);
    }

    @Test
    void delete_removesTaskById() {
        Task first = repository.save("First");
        Task second = repository.save("Second");

        repository.delete(first.getID());

        assertThat(repository.findAll()).containsExactly(second);
        assertThat(repository.findById(first.getID())).isNull();
        assertTask(repository.findById(second.getID()), second.getID(), "Second");
    }

    @Test
    void delete_isNoOpWhenTaskDoesNotExist() {
        repository.save(DEFAULT_TITLE);

        repository.delete(99L);

        assertThat(repository.findAll()).hasSize(1);
    }
}
