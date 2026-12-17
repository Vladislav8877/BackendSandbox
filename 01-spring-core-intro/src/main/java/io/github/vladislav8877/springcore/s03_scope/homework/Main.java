package io.github.vladislav8877.springcore.s03_scope.homework;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s03_scope.homework");

        TaskContext taskContextOne = context.getBean(TaskContext.class);
        TaskContext taskContextTwo = context.getBean(TaskContext.class);
        System.out.println(taskContextOne == taskContextTwo);

        JobRunner jobRunner = context.getBean(JobRunner.class);
        jobRunner.printTaskContext();
        jobRunner.printTaskContext();
        jobRunner.printTaskContext();
    }
}