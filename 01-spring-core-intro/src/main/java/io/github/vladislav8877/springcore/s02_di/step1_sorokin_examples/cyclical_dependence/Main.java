package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.cyclical_dependence;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.cyclical_dependence");

        Task task = context.getBean(Task.class);
        System.out.println(task);

        TaskManager taskManager = context.getBean(TaskManager.class);
        taskManager.printTask();
    }
}

/*
 * В данном случае возникает циклическая зависимость (Circular Dependency).
 *
 * Spring сканирует указанные пакеты, ищет классы, помеченные
 * компонентными аннотациями (@Component, @Service и т.д.),
 * регистрирует их определения (BeanDefinition), а затем
 * создаёт экземпляры классов (бины) и внедряет зависимости.
 *
 * В нашей ситуации для создания Task требуется TaskManager,
 * а для создания TaskManager требуется Task.
 *
 * При использовании Constructor Injection возникает проблема:
 * Spring не может создать ни один из объектов, поскольку
 * каждому из них для вызова конструктора необходим другой объект.
 *
 * Решение: использовать Setter Injection для одной из зависимостей.
 *
 * Тогда Spring сможет сначала создать экземпляр Task без TaskManager,
 * затем создать TaskManager, передав ему раннюю ссылку на Task,
 * и после этого внедрить готовый TaskManager в Task через сеттер.
 *
 * Таким образом, циклическая зависимость разрешается за счёт
 * разделения создания объекта и внедрения одной из его зависимостей.
 */