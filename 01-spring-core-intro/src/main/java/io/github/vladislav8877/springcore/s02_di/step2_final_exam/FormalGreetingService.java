package io.github.vladislav8877.springcore.s02_di.step2_final_exam;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class FormalGreetingService implements GreetingService {

    public FormalGreetingService() {
        System.out.println("[FormalGreetingService] created");
    }

    @Override
    public String greet(String name) {
        return "Good afternoon " + name + ", how you doing?";
    }

    @Override
    public String toString() {
        return "FormalGreetingService{}";
    }
}
