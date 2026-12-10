package io.github.vladislav8877.springcore.s02_di.step1_sorokin_examples.field_injection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TaskManager {

    @Autowired
    private Task task;

    public TaskManager() {
    }

    public void printTask() {
        System.out.println("Current task: " + task.toString());
    }
}

// в этом примере @Autowired мы указываем прямо над полем,
// конструктор пустой (Spring создаёт изначально этот класс с помощью конструктора без параметров)
// и дальше с помощью механизма рефлексии прокидывает зависимость напрямую в поле после того как создался TaskManager
// почему поле не final? потому что так поле требует чтобы оно было проинициализировано до использования
// а данная переменная будет проинициализированно Spring-ом после создания TaskManager