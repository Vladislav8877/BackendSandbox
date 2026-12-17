package io.github.vladislav8877.springcore.s03_scope.homework;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import static java.util.UUID.randomUUID;
@Component
@Scope("prototype")
public class TaskContext {

    private final String id = randomUUID().toString();

    public String id() {return id;}

    @Override
    public String toString() {
        return "TaskContext{" +
                "id='" + id + '\'' +
                '}';
    }
}