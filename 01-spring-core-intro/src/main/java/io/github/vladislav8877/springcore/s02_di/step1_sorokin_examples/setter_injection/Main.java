package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.setter_injection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.setter_injection");

//        Task task = context.getBean(Task.class);
//        System.out.println(task);
        TaskManager taskManager = context.getBean(TaskManager.class);
        taskManager.printTask();
    }
}

// а что будет, если bean который нужен сервису - Spring не сможет найти его в контексте ?
// при старте контекста - контекст будет падать с ошибкой. Контекст стартануть не сможет если нету нужного бина
// если нам нужно чтобы контекст стартанул если программа может работать в разных условиях
// тогда можно использовать @Autowired(required = false)) - по стандарту если провалится boolean = true
// а мы говорим этой строчкой, что этот бин может как прийти так и не прийти, и ты Spring должен поднять контекст
// и у нас теперь может спокойно прийти null
