package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.cyclical_dependence;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Task {
    private final String name;
    private final Long duration;
    private TaskManager taskManager;

//    public Task(TaskManager taskManager) {
//        this.name = "task";
//        this.duration = 60L;
//        this.taskManager = taskManager;
//    }
    public Task() {
        this.name = "Task";
        this.duration = 60L;
    }

    @Autowired
    public void setTaskManager(TaskManager taskmanager) {
        this.taskManager = taskmanager;
    }

    // public Task(@Lazy TaskManager taskManager) {
    //    this.taskManager = taskManager; }
    // @Lazy — откладывает создание реального бина TaskManager до момента его первого использования.
    // При поднятии ApplicationContext вместо самого TaskManager создаётся прокси-объект.
    // Когда происходит обращение к этому прокси, он запрашивает у ApplicationContext
    // реальный бин TaskManager, который создаётся только при первом обращении.
    // После этого прокси перенаправляет вызовы методов реальному объекту.

    public String getName() {
        return name;
    }

    public Long getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Task{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                '}';
    }
}
