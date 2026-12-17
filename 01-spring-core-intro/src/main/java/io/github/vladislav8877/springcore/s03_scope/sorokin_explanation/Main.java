package io.github.vladislav8877.springcore.s03_scope.sorokin_explanation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s03_scope.sorokin_explanation");

        Task task1 = context.getBean(Task.class);
        Task task2 = context.getBean(Task.class);
        System.out.println(task1 == task2);

        TaskManager taskManager = context.getBean(TaskManager.class);
        taskManager.printTask();
        taskManager.printTask();
        taskManager.printTask();

        TaskExecutor taskExecutor = context.getBean(TaskExecutor.class);
        taskExecutor.executeTask();
        taskExecutor.executeTask();
        taskExecutor.executeTask();
    }
}
