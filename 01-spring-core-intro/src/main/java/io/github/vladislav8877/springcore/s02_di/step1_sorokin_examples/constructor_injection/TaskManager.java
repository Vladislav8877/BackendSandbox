package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.constructor_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskManager {

    private final Task task;

    @Autowired
    public TaskManager(Task task) {
        this.task = task;
    }

    public void printTask() {
        System.out.println("Current task: " + task.toString());
    }
}

// Все зависимости Spring прокидывает через этот конструктор