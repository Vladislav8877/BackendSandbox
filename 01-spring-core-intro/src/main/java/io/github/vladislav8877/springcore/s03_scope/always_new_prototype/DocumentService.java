package io.github.vladislav8877.springcore.s03_scope.always_new_prototype;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;

@Component
public class DocumentService {
    private final ObjectProvider<Stamp> stampProvider;
    /*
    ObjectProvider<T> — «поставщик» бина. Внедряется вместо самого бина.
    При каждом getObject() идёт новый запрос к контейнеру,
    поэтому для prototype приходит свежий объект. ApplicationContext в бизнес-логику не тянется.
     */

    public DocumentService(ObjectProvider<Stamp> stampProvider) {
        this.stampProvider = stampProvider;
    }
    // Мы внедряем не сам Stamp, а специальный объект Spring — ObjectProvider,
    // который умеет получать экземпляры Stamp из контейнера.

    public void printStamp() {
        Stamp stamp = stampProvider.getObject();
        System.out.println("Stamp id: " + stamp.id());
    }
    /*
    1. Вызывается getObject().
    2. ObjectProvider обращается к контейнеру Spring за экземпляром Stamp.
    3. Поскольку Stamp имеет Scope Prototype, Spring создаёт новый экземпляр.
    4. Полученный объект сохраняется в локальной переменной stamp.
     */
}