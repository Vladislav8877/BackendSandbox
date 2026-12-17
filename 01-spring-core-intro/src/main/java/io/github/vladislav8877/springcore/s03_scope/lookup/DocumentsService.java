package io.github.vladislav8877.springcore.s03_scope.lookup;

import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Component;

@Component
public class DocumentsService {

    public void printStamp() {
        Stamp stamp = stamp();
        System.out.println("Stamp id: " +stamp.id());
    }

    /*
    Когда Spring создаёт DocumentService, он видит аннотацию @Lookup.
    Далее Spring использует специальный механизм: создаёт подкласс DocumentsService и переопределяет метод stamp().
     */

    @Lookup
    protected Stamp stamp() {
        return null;
    }

    /*
    @Override
    protected Stamp stamp() {
    return applicationContext.getBean(Stamp.class);
    } - Это условное представление, а не буквальный код, который генерирует Spring.
     */
}