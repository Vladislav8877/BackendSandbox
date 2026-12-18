package io.github.vladislav8877.springcore.s04_bean_lifecycle.sorokin_explanation;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

public class MetricsReporter {
    public MetricsReporter() {
        System.out.println("[MetricsReporter] constructor");
    }

    @PostConstruct
    public void init() {
        System.out.println("[MetricsReporter] @PostConstruct init");
    }

    @PreDestroy
    public void shutdown() {
        System.out.println("[MetricsReporter] @PreDestroy shutdown");
    }
}
