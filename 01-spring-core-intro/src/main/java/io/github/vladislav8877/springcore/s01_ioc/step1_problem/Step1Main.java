package io.github.vladislav8877.springcore.s01_ioc.step1_problem;

public class Step1Main {
    public static void main(String[] args) {
        NotificationManager manager = new NotificationManager();
        manager.sendWelcome("emailVlad@gmail.com");
    }
}