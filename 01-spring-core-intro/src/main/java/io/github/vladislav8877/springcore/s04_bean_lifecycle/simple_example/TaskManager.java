package io.github.vladislav8877.springcore.s04_bean_lifecycle.simple_example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")
public class TaskManager {
    private final Task task;

    public TaskManager(Task task) {
        this.task = task;
    }

    @PostConstruct
    public void postConstructor() {
        System.out.println("taskManager post construct");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("taskManager pre destroy");
    }

    public void printTask() {
        System.out.println("Current task: " + task.toString());
    }
}
