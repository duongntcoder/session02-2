package com.example.product_management.repository;

import com.example.product_management.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepository {

    private final List<Task> tasks = new ArrayList<>();

    public TaskRepository() {

        tasks.add(new Task(1, "Learn Java", "Java Basics", "HIGH", 1));
        tasks.add(new Task(2, "Learn Spring", "Spring Boot", "HIGH", 1));
        tasks.add(new Task(3, "Database Design", "Design PostgreSQL", "MEDIUM", 2));
        tasks.add(new Task(4, "Write Report", "Finish Report", "LOW", 2));
        tasks.add(new Task(5, "Testing", "Unit Test", "HIGH", 3));
        tasks.add(new Task(6, "Fix Bug", "Resolve Login Bug", "HIGH", 3));
        tasks.add(new Task(7, "Meeting", "Project Meeting", "LOW", 1));
        tasks.add(new Task(8, "Deploy", "Deploy Project", "MEDIUM", 2));
        tasks.add(new Task(9, "Documentation", "Write API Docs", "LOW", 3));
        tasks.add(new Task(10, "Presentation", "Prepare Slides", "HIGH", 1));

    }

    public List<Task> findAll() {
        return tasks;
    }

}