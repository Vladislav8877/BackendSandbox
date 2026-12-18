package io.github.vladislav8877.springcore.s04_bean_lifecycle.sorokin_explanation;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class RequestContext {
    private final Long createdAt = System.nanoTime();

    public RequestContext() {
        System.out.println("[RequestContext] constructor, createdAt=" + createdAt);
    }

    @PostConstruct
    public void init() {
        System.out.println("[RequestContext] @PostConstruct init, createdAt=" + createdAt);
    }

    @PreDestroy
    public void shutdown() {
        System.out.println("[RequestContext] @PreDestroy shutdown, createdAt=" + createdAt);
    }

}
