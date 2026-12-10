package io.github.vladislav8877.springcore.s02_di.step2_final_exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterField {

    @Autowired
    private GreetingService greetingService;

    public GreetingPrinterField() {
        System.out.println("[GreetingPrinterField] created, got: " + greetingService);
    }

    public void printGreet(String name) {
        String text = greetingService.greet(name);
        System.out.println(text);
    }
}
