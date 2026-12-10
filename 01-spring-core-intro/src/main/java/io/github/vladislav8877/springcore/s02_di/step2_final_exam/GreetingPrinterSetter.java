package io.github.vladislav8877.springcore.s02_di.step2_final_exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class GreetingPrinterSetter {

    private GreetingService greetingService;

    public GreetingPrinterSetter() {
        System.out.println("[GreetingPrinterSetter] created, got: " + greetingService);
    }

    @Autowired
    public void setter(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public void printGreet(String name) {
        String text = greetingService.greet(name);
        System.out.println(text);
    }
}
