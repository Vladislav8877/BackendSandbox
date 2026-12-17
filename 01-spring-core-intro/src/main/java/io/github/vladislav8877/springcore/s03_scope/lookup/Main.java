package io.github.vladislav8877.springcore.s03_scope.lookup;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s03_scope.lookup");

        DocumentsService service = context.getBean(DocumentsService.class);
        service.printStamp();
        service.printStamp();
        service.printStamp();

        /*
        1. Вызывается printStamp().
        2. Внутри вызывается stamp().
        3. Spring переопределённым методом запрашивает Stamp из контейнера.
        4. Поскольку у Stamp Scope Prototype, создаётся новый экземпляр.
        При каждом вызове printStamp() будет новый Stamp.
         */
    }
}