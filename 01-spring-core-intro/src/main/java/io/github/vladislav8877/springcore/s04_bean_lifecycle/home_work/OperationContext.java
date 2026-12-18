package io.github.vladislav8877.springcore.s04_bean_lifecycle.home_work;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class OperationContext {
    public OperationContext() {
        System.out.println("[OperationContext] constructor");
    }

    @PostConstruct
    public void init() {
        System.out.println("[OperationContext] @PostConstruct init");
    }

    @PreDestroy
    public void shutdown() {
        System.out.println("[OperationContext] @PreDestroy shutdown");
    }
}