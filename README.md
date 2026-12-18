# BackendSandbox

Практический репозиторий по Java Backend: небольшие упражнения и эксперименты по темам backend. Каждая тема лежит в отдельном Maven-модуле со своими зависимостями и точкой входа.
Крупные проекты (итоговые работы по модулям и основной проект **employeeRegistry**) живут в отдельных репозиториях и здесь только перечислены.

## Стек
- Java 21
- Maven (multi-module)
- Spring Framework 7.0.9
- Git / GitHub (ветки, Pull Request, теги)

## Структура репозитория
```
BackendSandbox/
├── pom.xml                      # родительский pom (packaging = pom)
├── 01-spring-core-intro/        # Spring Core: введение, IoC, DI, scope бинов
└── ...                          # новые модули добавляются по мере прохождения тем
```

Каждый модуль собирается независимо:
```
mvn -pl 01-spring-core-intro verify
```

Сборка всех модулей:
```
mvn verify
```

## Программа и прогресс
### Spring Core
- [x] Введение: роль Spring, экосистема, зависимости между классами
- [x] Inversion of Control (IoC) и ApplicationContext
- [x] Dependency Injection (DI): конструктор, поле, сеттер, циклические зависимости
- [ ] Создание бинов: Java-конфигурация, аннотации, XML
- [ ] Жизненный цикл бина
- [x] Scope бинов: Singleton, Prototype
- [ ] Внешние файлы свойств (.properties)
- [ ] Aspect-Oriented Programming (AOP)
- [ ] Итоговая работа: консольное банковское приложение (отдельный репозиторий)

## Практика по пакетам: 01-spring-core-intro
Базовый путь: `01-spring-core-intro/src/main/java/io/github/vladislav8877/springcore/`.
В каждом пакете своя точка входа с `main`, запуск: Run рядом с `main`.

### s01_ioc: IoC и ApplicationContext
| Пакет | Что показывает |
|-------|----------------|
| `step1_problem` | Жёсткая связность: `NotificationManager` сам создаёт `EmailService` через `new` |
| `step2_di` | DI через конструктор, заглушка `FakeEmailService` для теста |
| `step2b_di_interface` | Зависимость от интерфейса `MessageSender`: две реализации и лямбда |
| `step3_javaconfig` | Java-конфиг: `@Configuration`, `@Bean`, `ApplicationContext`, singleton, имена бинов |
| `step4_scan` | `@Component` и `@ComponentScan`, анти-паттерн с `new` внутри бина |
| `step5_sorokin` | Пример написания scan от Павла Сорокина |
| `step6_example` | Примеры с кратким описанием: когда нужно использовать Spring с интерфейсом |
| `step7_claude` | Самостоятельные задачи: цепочка `PaymentService → OrderService → OrderController` через `@Configuration`/`@Bean`; два бина одного интерфейса (`@Qualifier`, `@Primary`, отдельные `@Bean`-методы, внедрение `Map<String, Interface>`) |

### s02_di: Dependency Injection
#### step1_sorokin_examples: способы внедрения по отдельности
| Пакет | Что показывает |
|-------|----------------|
| `constructor_injection` | Внедрение через конструктор: зависимость обязательна, поле можно сделать `final`, объект не создаётся в неполном состоянии |
| `field_injection` | Внедрение через поле (`@Autowired`): минимум кода, но зависимость скрыта, поле нельзя сделать `final`, класс неудобно создавать в тесте без Spring |
| `setter_injection` | Внедрение через сеттер: подходит для необязательных или заменяемых зависимостей |
| `cyclical_dependence` | Циклическая зависимость `A → B → A`: почему она возникает, как проявляется при конструкторном внедрении и как её устранить (пересмотр дизайна, сеттер, `@Lazy`) |

#### step2_final_exam: как DI пишут в проектах
Мини-проект, который собирает всё вместе: реализации зависят от абстракции, а зависимость внедряется тремя способами.

| Класс / интерфейс | Роль |
|-------------------|------|
| `GreetingService` | Абстракция (интерфейс), от неё зависят потребители |
| `FormalGreetingService` | Реализация: формальное приветствие |
| `FriendlyGreetingService` | Реализация: дружеское приветствие |
| `GreetingPrinterConstructor` | Потребитель: `GreetingService` внедряется через конструктор |
| `GreetingPrinterField` | Потребитель: `GreetingService` внедряется через поле |
| `GreetingPrinterSetter` | Потребитель: `GreetingService` внедряется через сеттер |
| `AppConfig` | Конфигурация контекста: регистрация бинов и выбор реализации |
| `Main` | Точка входа: создаёт `ApplicationContext`, получает бины и проверяет результат |

**Выводы по DI:**
- По умолчанию используем конструкторное внедрение (обязательные зависимости, `final`, простое тестирование без Spring)
- Сеттер только для необязательных зависимостей
- Внедрение через поле в новом коде не применяем
- Классы зависят от интерфейсов, а не от конкретных реализаций
- Циклическую зависимость лечим пересмотром дизайна, а не обходными приёмами

### s03_scope: Scope бинов
Каждый пакет сканирует только себя (`new AnnotationConfigApplicationContext("<пакет>")`): в разных пакетах лежат классы с одинаковыми именами (`Stamp`, `DocumentService`), и при общем сканировании их имена бинов конфликтуют.

| Пакет | Что показывает |
|-------|----------------|
| `problem_01` | Singleton с изменяемым полем (`AuditService.lastUser`): общее состояние между потоками, race condition. Решение: stateless-сервис `CorrectAuditService`, данные приходят параметром метода |
| `problem_02` | Prototype `Stamp`, внедрённый через конструктор в singleton `DocumentService`: объект создаётся один раз, пять вызовов дают один и тот же id |
| `sorokin_explanation` | Пример с курса: prototype `Task` внедряется в singleton `TaskManager` и `TaskExecutor`, каждый держит свою единственную ссылку; `getBean(Task.class)` дважды даёт разные объекты |
| `always_new_prototype` | `ObjectProvider<Stamp>`: новый prototype при каждом `getObject()`, `ApplicationContext` в бизнес-логику не тянется |
| `lookup` | `@Lookup`: Spring создаёт подкласс и подменяет метод `stamp()`, каждый вызов возвращает новый prototype |
| `homework` | Закрепление `@Lookup`: `JobRunner` получает новый prototype `TaskContext` при каждом вызове `printTaskContext()` |

**Выводы по scope:**
- Scope определяет, сколько экземпляров создаёт контейнер и когда он их отдаёт; по умолчанию singleton (один на `ApplicationContext`, а не на JVM)
- Singleton-бины используются разными потоками, поэтому делаем их stateless: данные запроса передаём параметрами и держим в локальных переменных
- Prototype создаётся при каждом запросе к контейнеру; обращение к полю с сохранённой ссылкой запросом не считается
- Prototype, внедрённый в singleton через конструктор, создаётся один раз; новый на каждую операцию получаем через `ObjectProvider<T>` или `@Lookup`
- Для prototype контейнер не вызывает destroy-колбэки (`@PreDestroy`), ресурсы освобождает вызывающий код
- Scope `request`, `session`, `application`, `websocket` доступны только в веб-контексте

### s04: Bean Life Cycle
Жизненный цикл бина в Spring Core: от создания до уничтожения и точки, в которые можно встроить свою логику.

**Этапы singleton-бина:** конструктор → setter/field injection → `@PostConstruct` → работа → `@PreDestroy` при закрытии контекста.

| Пакет | Что показывает |
|-------|----------------|
| `sorokin_explanation` | Порядок вызовов конструктора, setter injection, `@PostConstruct` и `@PreDestroy`; singleton и prototype |
| `simple_example` | Lifecycle-коллбэки у компонентов, найденных через component scan |
| `home_work` | Сравнение singleton и prototype: сколько раз создаётся бин, у кого вызывается `@PreDestroy` |
| `task_01_pool` | Проверка настроек в `@PostConstruct` (fail fast при ошибке) и освобождение ресурсов в `@PreDestroy`; порядок уничтожения зависимых бинов |

**Ключевые выводы**
- `@PostConstruct` срабатывает после внедрения зависимостей: у singleton один раз, у prototype при каждом создании.
- `@PreDestroy` вызывается только у singleton и только при закрытии контекста. Для prototype очистка лежит на разработчике.
- Исключение в `@PostConstruct` не даёт контексту подняться.
- Зависимые бины уничтожаются раньше тех, от которых зависят.

**Запуск:** метод `main` в каждом пакете.

### Следующие модули
---

## Рабочий процесс
- Ветка на тему или версию, небольшие коммиты в формате `feat:`, `refactor:`, `test:`, `docs:`, `chore:`
- Изменения в `main` попадают через Pull Request
- Ruleset на `main`: запрет удаления ветки, запрет force push