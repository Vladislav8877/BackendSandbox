package io.github.vladislav8877.springcore.s03_scope.problem_01;

import org.springframework.stereotype.Component;

@Component
public class AuditService {

    private String lastUser;

    public void audit(String user) {
        lastUser = user;
        System.out.println("Audit for: " + lastUser);
    }
}

/*
Spring по умолчанию создаёт Singleton-бин в одном экземпляре. Все потоки, которые одновременно вызывают
метод одного бина - обращаются к одному объекту AuditService.
Поле lastUser является общим для всех потоков.
Поэтому один поток может перезаписать значение, которое использует другой поток.

Это приводит к Race Condition (состоянию гонки) — непредсказуемому поведению
при одновременном доступе к общим изменяемым данным.
 */