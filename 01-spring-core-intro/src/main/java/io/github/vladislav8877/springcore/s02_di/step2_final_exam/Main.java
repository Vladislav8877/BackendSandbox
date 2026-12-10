package io.github.vladislav8877.springcore.s02_di.step2_final_exam;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("---");

        FriendlyGreetingService friendly = context.getBean(FriendlyGreetingService.class); // поиск по конкрет. классу реализ.
        System.out.println(friendly.greet("Vlad"));

        FormalGreetingService formal = context.getBean(FormalGreetingService.class);
        System.out.println(formal.greet("Ivan"));

        System.out.println("---");

        GreetingService serviceFun = context.getBean("friendlyGreetingService",GreetingService.class); // поиск по типу интерфейса, который падает если не указать конкретный тип реализ.
        System.out.println(serviceFun.greet("Vlad"));

        GreetingService serviceFor = context.getBean("formalGreetingService",GreetingService.class);
        System.out.println(serviceFor.greet("Vlad"));

        System.out.println("---");

        GreetingPrinterConstructor constructor = context.getBean(GreetingPrinterConstructor.class);
        constructor.printGreet("Goga");

        GreetingPrinterField field = context.getBean(GreetingPrinterField.class);
        field.printGreet("Igor");

        GreetingPrinterSetter setter = context.getBean(GreetingPrinterSetter.class);
        setter.printGreet("Vov");
    }
}
