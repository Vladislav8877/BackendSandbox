package io.github.vladislav8877.springcore.s04_bean_lifecycle.task_01_pool;

import jakarta.annotation.PreDestroy;

public class ReportService {
    private final FakeConnectionPool fakeConnectionPool;

    public ReportService(FakeConnectionPool fakeConnectionPool) {
        this.fakeConnectionPool = fakeConnectionPool;
    }

    @PreDestroy
    public void shutdown() {
        System.out.println("[ReportService] shutdown");
    }
}
