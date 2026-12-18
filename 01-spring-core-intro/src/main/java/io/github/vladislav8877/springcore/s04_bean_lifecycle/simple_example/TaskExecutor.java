package io.github.vladislav8877.springcore.s04_bean_lifecycle.simple_example;

import org.springframework.stereotype.Component;

@Component
public class TaskExecutor {
    private final Task task;

    public TaskExecutor(Task task) {
        this.task = task;
    }

    public void executeTask() {
        System.out.println("Execute task with name: %s, total seconds %s"
                .formatted(task.getName(), task.getDuration()));
    }
}
