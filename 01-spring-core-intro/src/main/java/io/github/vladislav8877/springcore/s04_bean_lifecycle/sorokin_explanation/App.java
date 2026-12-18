package io.github.vladislav8877.springcore.s04_bean_lifecycle.sorokin_explanation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("---- context started ----");

        OrderProcessor processor = context.getBean(OrderProcessor.class);
        processor.process();

        System.out.println("---- request prototype beans ----");
        RequestContext c1 = context.getBean(RequestContext.class);
        RequestContext c2 = context.getBean(RequestContext.class);

        System.out.println("c1 == c2 ? " + (c1 == c2));

        System.out.println("---- closing context ----");
        context.close();

        System.out.println("---- context closed ----");
    }
}
