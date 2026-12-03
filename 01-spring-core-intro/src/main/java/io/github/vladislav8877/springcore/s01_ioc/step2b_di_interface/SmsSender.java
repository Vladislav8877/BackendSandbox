package io.github.vladislav8877.springcore.s01_ioc.step2b_di_interface;

public class SmsSender implements MessageSender {

    @Override
    public void send(String to, String text) {
        System.out.println("SMS -> " + to + ": " + text);
    }
}