package io.github.vladislav8877.springcore.s04_bean_lifecycle.sorokin_explanation;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;

public class OrderProcessor {
    private MetricsReporter reporter;

    public OrderProcessor() {
        System.out.println("[OrderProcessor] constructor");
    }

    @Autowired
    public void setReporter(MetricsReporter reporter) {
        this.reporter = reporter;
        System.out.println("[OrderProcessor] @Autowired setter injection");
    }

    @PostConstruct
    public void init() {
        System.out.println("[OrderProcessor] @PostConstruct init");
    }

    @PreDestroy
    public void shutdown() {
        System.out.println("[OrderProcessor] @PreDestroy shutdown");
    }

    public void process() {
        System.out.println("[OrderProcessor] process order");
    }
}
