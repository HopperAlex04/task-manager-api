package com.taskmanager.support;

import static org.assertj.core.api.Assertions.assertThat;

import com.taskmanager.Task;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Central place for test data and assertions. When adding task fields, update
 * {@link #taskRequestBody}, {@link #taskJson}, and {@link #assertTask} only.
 */
public final class TaskTestFixtures {

    public static final String DEFAULT_TITLE = "Sample task";
    public static final String UPDATED_TITLE = "Updated task";

    private TaskTestFixtures() {}

    public static Map<String, String> taskRequestBody(String title) {
        Map<String, String> body = new LinkedHashMap<>();
        body.put("title", title);
        return body;
    }

    public static String taskJson(String title) {
        return "{\"title\":\"" + escapeJson(title) + "\"}";
    }

    public static Task task(long id, String title) {
        return new Task(id, title);
    }

    public static void assertTask(Task task, long expectedId, String expectedTitle) {
        assertThat(task).isNotNull();
        assertThat(task.getID()).isEqualTo(expectedId);
        assertThat(task.getTitle()).isEqualTo(expectedTitle);
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
