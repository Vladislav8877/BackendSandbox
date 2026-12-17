package io.github.vladislav8877.springcore.s03_scope.problem_02;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Stamp {
    private final String id = java.util.UUID.randomUUID().toString();

    public String id() {
        return id;
    }
}
