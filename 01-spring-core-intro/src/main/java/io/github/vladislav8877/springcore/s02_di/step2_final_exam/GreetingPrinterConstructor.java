package io.github.vladislav8877.springcore.s02_di.step2_final_exam;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterConstructor {

    private final GreetingService greetingService;

    public GreetingPrinterConstructor(@Qualifier("friendlyGreetingService") GreetingService greetingService) {
        this.greetingService = greetingService;
        System.out.println("[GreetingPrinterConstructor] created, got: " + greetingService);
    }

    public void printGreet(String name) {
        String text = greetingService.greet(name);
        System.out.println(text);
    }
}
