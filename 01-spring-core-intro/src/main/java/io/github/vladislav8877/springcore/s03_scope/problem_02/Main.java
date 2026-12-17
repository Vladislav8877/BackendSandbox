package io.github.vladislav8877.springcore.s03_scope.problem_02;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("io.github.vladislav8877.springcore.s03_scope.problem_02");

        Stamp s1 = context.getBean(Stamp.class);
        Stamp s2 = context.getBean(Stamp.class);

        System.out.println(s1.id());
        System.out.println(s2.id());
        System.out.println(s1 == s2);
        System.out.println("-----");

        DocumentService service = context.getBean(DocumentService.class);
        service.printStamp();
        service.printStamp();
        service.printStamp();
        service.printStamp();
        service.printStamp();
    }
}

/*
Несмотря на то что Stamp имеет Scope Prototype,
при внедрении через конструктор в DocumentService он создаётся только один раз — во время создания Singleton-бина.
Полученный экземпляр сохраняется в поле stamp,
поэтому при каждом вызове printStamp() используется один и тот же объект и выводится один и тот же ID.

Почему так происходит?
Spring создаёт новый Prototype-экземпляр при каждом запросе этого бина из контейнера,
но повторные обращения к полю stamp не являются новыми запросами к контейнеру.

Главное правило: если Prototype-бин внедряется непосредственно в Singleton через конструктор,
он создаётся один раз при создании Singleton и далее используется через сохранённую ссылку.
Его Scope остаётся Prototype, но автоматически новый экземпляр при каждом вызове метода не создаётся.
 */