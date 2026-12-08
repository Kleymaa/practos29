package ru.college.ci;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TaskService {
    private final List<String> tasks = new ArrayList<>();

    public void addTask(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название задачи не может быть пустым");
        }
        tasks.add(title.trim());
    }

    public boolean removeTask(String title) {
        return tasks.remove(title);
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public List<String> getAllTasks() {
        return Collections.unmodifiableList(tasks);
    }
}