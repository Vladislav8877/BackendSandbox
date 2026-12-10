package io.github.vladislav8877.springcore.s02_di.step2_final_exam;

import org.springframework.stereotype.Component;

@Component
public class FriendlyGreetingService implements GreetingService {

    public FriendlyGreetingService() {
        System.out.println("[FriendlyGreetingService] created");
    }

    @Override
    public String greet(String name) {
        return "Hello " + name + ", brother - how are you!?";
    }

    @Override
    public String toString() {
        return "FriendlyGreetingService{}";
    }
}
