package io.github.vladislav8877.springcore.s04_bean_lifecycle.task_01_pool;

import org.springframework.beans.factory.BeanCreationException;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        try(AnnotationConfigApplicationContext context =
                    new AnnotationConfigApplicationContext(GoodConfig.class)) {
            System.out.println("---- good context started ----");
        }

        try(var ctx = new AnnotationConfigApplicationContext(BrokenConfig.class)) {
            System.out.println("never printed");
        } catch (BeanCreationException e) {
            System.out.println("Context failed: " + e.getMostSpecificCause().getMessage());
        }
    }
}
