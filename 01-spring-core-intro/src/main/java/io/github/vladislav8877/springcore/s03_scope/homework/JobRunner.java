package io.github.vladislav8877.springcore.s03_scope.homework;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public class JobRunner {

    public void printTaskContext() {
        TaskContext taskContext = taskContext();
        System.out.println("TaskContext id: " + taskContext.id());
    }

    @Lookup
    protected TaskContext taskContext() {
        return null;
    }

}