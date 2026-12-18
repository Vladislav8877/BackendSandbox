package io.github.vladislav8877.springcore.s04_bean_lifecycle.task_01_pool;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GoodConfig {

    @Bean
    public FakeConnectionPool fakeConnectionPool() {
        return new FakeConnectionPool("jdbc:fake://localhost/db",3);
    }

    @Bean
    public ReportService reportService(FakeConnectionPool fakeConnectionPool) {
        return new ReportService(fakeConnectionPool);
    }
}
