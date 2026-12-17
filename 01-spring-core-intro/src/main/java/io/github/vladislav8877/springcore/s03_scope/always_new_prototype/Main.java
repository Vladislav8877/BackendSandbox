package io.github.vladislav8877.springcore.s03_scope.always_new_prototype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context
                = new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s03_scope.always_new_prototype");


        Stamp stampOne = context.getBean(Stamp.class);
        Stamp stampTwo = context.getBean(Stamp.class);
        System.out.println(stampOne == stampTwo);

        DocumentService service = context.getBean(DocumentService.class);
        service.printStamp();
        service.printStamp();
        service.printStamp();


        /*
        Мы сохраняем DocumentService как Singleton,
        но при этом можем получать новые экземпляры Prototype-бина по требованию.

        Главное отличие:
        - Stamp — внедряем непосредственно один раз при создании DocumentService.
        - ObjectProvider<Stamp> — внедряем поставщика, через которого можем запрашивать новые экземпляры Stamp тогда,
        когда они нам нужны.
         */
    }
}