package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.setter_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskManager {

    private Task task;

    public TaskManager() {
    }

    @Autowired
    public void setTask(@Autowired(required = false) Task task) {
        this.task = task;
    }

    public void printTask() {
        if (task == null) {
            System.out.println("No current task");
        } else {
            System.out.println("Current task: " + task.toString());
        }
    }
}

// когда Spring создаст TaskManager с помощью конструктора без параметров, проверит есть ли аннотации по типу @Autowired
// и вызовет все эти методы и передаст туда все нужные бины