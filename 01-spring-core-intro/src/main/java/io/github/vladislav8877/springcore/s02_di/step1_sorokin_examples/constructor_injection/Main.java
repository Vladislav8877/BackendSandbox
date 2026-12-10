package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.constructor_injection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.constructor_injection");

        Task task = context.getBean(Task.class);
        System.out.println(task);
        TaskManager taskManager = context.getBean(TaskManager.class);
        taskManager.printTask();

        // Spring создал TaskManager с помощью единственного конструктора

    }
}
