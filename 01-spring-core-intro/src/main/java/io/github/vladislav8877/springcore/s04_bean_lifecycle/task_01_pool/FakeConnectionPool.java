package io.github.vladislav8877.springcore.s04_bean_lifecycle.task_01_pool;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.util.ArrayList;
import java.util.List;

public class FakeConnectionPool {
    private final String url;
    private final int size;
    private final List<String> connections = new ArrayList<>();

    public FakeConnectionPool(String url, int size) {
        this.url = url;
        this.size = size;
    }

    @PostConstruct
    public void init() {
        if (url == null || url.isBlank()) throw new IllegalStateException("url must be set"); // fail fast
        if (size <= 0) throw new IllegalStateException("size must be > 0");
        for (int i = 0; i <= size; i++) connections.add("conn-" + i); // легкая подготовка
        System.out.println("[Pool] opened " + connections.size() + " connections to " + url);

    }

    @PreDestroy
    public void shutdown() {
        connections.clear(); // освобождаем ресурс
        System.out.println("[Pool] closed all connections");
    }
}