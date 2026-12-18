package io.github.vladislav8877.springcore.s04_bean_lifecycle.home_work;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {   // close() вызовется автоматически

            System.out.println("---- context started ----");

            AppLogger loggerOne = context.getBean(AppLogger.class);
            AppLogger loggerTwo = context.getBean(AppLogger.class);
            System.out.println("logger one == two: " + (loggerOne == loggerTwo));

            System.out.println("---- request OperationContext x3 ----");
            OperationContext ctxOne = context.getBean(OperationContext.class);
            OperationContext ctxTwo = context.getBean(OperationContext.class);
            OperationContext ctxThree = context.getBean(OperationContext.class);
            System.out.println("ctx one == two: " + (ctxOne == ctxTwo));
            System.out.println("ctx one == three: " + (ctxOne == ctxThree));
            System.out.println("ctx two == three: " + (ctxTwo == ctxThree));

            System.out.println("---- closing context ----");
        }
        System.out.println("---- context closed ----");
    }
}