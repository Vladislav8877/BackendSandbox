package io.github.vladislav8877.springcore.s03_scope.problem_02;

import org.springframework.stereotype.Component;

@Component
public class DocumentService {
    private final Stamp stamp;

    public DocumentService(Stamp stamp) {
        // Stamp создастся здесь один раз, когда создается DocumentService
        this.stamp = stamp;
    }

    public void printStamp() {
        System.out.println("Stamp id: " + stamp.id());
    }
}
