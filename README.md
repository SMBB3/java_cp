# Таверна «Весёлый гном»: 23 паттерна GoF в консольном проекте

Учебный проект на Java: консольная симуляция таверны. В таверну приходят гости разных рас (человек, эльф, гном, орк), у каждого есть голод, золото и возраст. Таверна кормит гостей, берёт плату, пополняет склад и переживает смену дней. Вокруг этой логики реализованы все 23 классических паттерна проектирования (Gang of Four): 5 порождающих, 7 структурных и 11 поведенческих.

Окон и графики нет. Весь вывод идёт текстом в консоль, у каждой строки есть метка паттерна: `[Singleton]`, `[Observer]`, `[State]` и так далее.

## Как запустить

1. Откройте папку проекта в IntelliJ IDEA как Maven-проект.
2. Убедитесь, что в `pom.xml` стоит `maven.compiler.release` 17 (или выше) и выбран JDK не ниже 17.
3. Запустите класс `tavern.Main` (файл `src/main/java/tavern/Main.java`).
4. Тесты: `mvn test` или кнопка запуска у папки `src/test`.

Если в консоли Windows вместо русских букв кракозябры, добавьте в параметры запуска `-Dstdout.encoding=UTF-8`.

Случайные гости зависят от числа `seed` (в `Main` это 42), поэтому вывод одинаков при каждом запуске. Хотите другую раскладку, поменяйте число в `.seed(42)`.

## С чего начинать читать

Откройте `../../Main.java`. Там 19 пронумерованных шагов, в каждом показан один или несколько паттернов, а в комментарии написано, какой именно. Дальше по названию пакета ищите нужный класс по таблице ниже.

Над каждым классом есть комментарий вида `[Observer: ConcreteObserver]`: в квадратных скобках паттерн, после двоеточия его роль в классической схеме.

## Папки и паттерны

Корень исходников: `src/main/java/tavern`.

### Порождающие паттерны (как создавать объекты)

| Папка | Паттерн | Файлы и их роли |
|---|---|---|
| `core` | **Singleton** | `TavernSimulator`: единственная таверна с золотом, складом, столами и списком гостей. Закрытый конструктор, доступ через `getInstance()` |
| `guests` | **Factory Method** | `GuestCreator` (Creator, метод `createGuest`), `HumanGuestCreator`, `ElfGuestCreator`, `DwarfGuestCreator`, `OrcGuestCreator` (ConcreteCreator), `GuestSpawner` выбирает случайного создателя |
| `hall` | **Abstract Factory** | `HallFactory` (AbstractFactory), `CommonHallFactory` и `RoyalHallFactory` (ConcreteFactory). Продукты семейства: стол `Table` (`WoodenTable`, `OakTable`) и тарелка `Plate` (`ClayPlate`, `SilverPlate`) |
| `hall` | **Prototype** | `Table.clone()`: копия стола с глубоким копированием мест `Seat`. Так расширяется зал |
| `config` | **Builder** | `TavernConfig.Builder`: пошаговая сборка настроек (золото, еда, столы, прирост еды, гости, seed, зал). `build()` выдаёт готовый `TavernConfig` |

### Структурные паттерны (как объединять объекты)

| Папка | Паттерн | Файлы и их роли |
|---|---|---|
| `supply` | **Adapter** | `DwarvenBrewery` (Adaptee, привозит бочки), `FoodSupplier` (Target), `BreweryAdapter` (Adapter, переводит бочки в единицы еды). `FarmSupplier` обычный поставщик |
| `news` | **Bridge** | `Announcement` (Abstraction), `ShortAnnouncement` и `FullAnnouncement` (RefinedAbstraction), `NoticeChannel` (Implementor), `BoardChannel` и `BardChannel` (ConcreteImplementor) |
| `menu` | **Composite** | `MenuItem` (Component), `Dish` (Leaf), `DishSet` (Composite, комплексный обед со скидкой) |
| `menu/decorators` | **Decorator** | `MenuItemDecorator` (Decorator), `ExtraPortionDecorator` и `SpicedDecorator` (ConcreteDecorator): двойная порция, специи |
| `facade` | **Facade** | `TavernFacade`: методы `serve`, `orderFromMenu`, `printReport` скрывают проверки, кормление и заказы |
| `races` | **Flyweight** | `RaceType` (Flyweight, общие данные расы), `RaceFactory` (FlyweightFactory, кэш). Имя, голод и золото гостя лежат в самом `Guest` |
| `storage` | **Proxy** | `Storage` (Subject), `RealStorage` (RealSubject), `StorageProxy` (защитный заместитель: брать и класть еду может только роль STAFF) |

### Поведенческие паттерны (как объекты взаимодействуют)

| Папка | Паттерн | Файлы и их роли |
|---|---|---|
| `door` | **Chain of Responsibility** | `DoorCheck` (Handler), проверки на входе: `NotSittingCheck`, `FreeTableCheck`, `FoodInStockCheck`, `GoldCheck`. Звенья связываются через `linkWith` |
| `commands` | **Command** | `Command` (интерфейс), `FeedGuestCommand`, `ExpelGuestCommand`, `NextDayCommand` (ConcreteCommand). Получатель команд: таверна. Отмена команды идёт через Memento |
| `rules` | **Interpreter** | `GuestExpression` (AbstractExpression), `RaceIsExpression`, `HungerAboveExpression`, `GoldBelowExpression` (Terminal), `AndExpression`, `OrExpression` (Nonterminal) |
| `queue` | **Iterator** | `GuestQueue` (Aggregate), `GuestIterator` (Iterator), `QueueIterator` и `HungryGuestIterator` (ConcreteIterator, второй пропускает сытых) |
| `service` | **Mediator** | `ServiceMediator` (Mediator), `HeadWaiter` (ConcreteMediator), `Waiter`, `Kitchen`, `Cashier` (Colleague) общаются только через старшего официанта |
| `core` и `guests` | **Memento** | `TavernSimulator.Memento` (снимок таверны) и `Guest.Memento` (снимок гостя). Хранитель: команды в `commands` |
| `observer` | **Observer** | `TavernObserver` (Observer), `AccountantObserver` и `AnnouncerObserver` (ConcreteObserver). Наблюдаемый (Subject): `TavernSimulator` |
| `guests/state` | **State** | `GuestState` (State), `WaitingState`, `SittingState`, `GoneState` (ConcreteState). Контекст: `Guest` |
| `pricing` | **Strategy** | `PricingStrategy` (Strategy), `StandardPricing`, `HappyHourPricing`, `RichGuestPricing` (ConcreteStrategy). Контекст: `TavernSimulator` |
| `routine` | **Template Method** | `DayRoutine` (AbstractClass, неизменяемый метод `run`), `NormalDay` и `FestivalDay` (ConcreteClass) |
| `visitor` | **Visitor** | `MenuVisitor` (Visitor), `PriceReportVisitor` (ConcreteVisitor). Посещает элементы меню `Dish`, `DishSet` и обёрнутые блюда |

## Как паттерны связаны между собой

Проект собран как одна таверна, а не как набор отдельных примеров.

- **Открытие таверны.** `TavernSimulator` (Singleton) открывается по `TavernConfig` (Builder). Зал создаёт `HallFactory` (Abstract Factory): столы и тарелку. Первые гости появляются через `GuestSpawner` (Factory Method), и все гости одной расы делят один `RaceType` (Flyweight).
- **Кормление гостя.** `TavernFacade` (Facade) гонит гостя через цепочку `DoorCheck` (Chain of Responsibility), затем таверна кормит гостя. Цену тарелки считает выбранная `PricingStrategy` (Strategy), состояние гостя меняет `GuestState` (State), событие получают наблюдатели (Observer).
- **Отмена.** Каждая команда (Command) перед выполнением делает снимок таверны (Memento), а `undo` восстанавливает его.
- **Новый день.** `DayRoutine` (Template Method) увеличивает голод, пополняет склад через `FoodSupplier` (в том числе через Adapter для пивоварни) и приглашает новых гостей.
- **Склад.** Доступ к еде ограничивает `StorageProxy` (Proxy).
- **Заказ из меню.** `Waiter`, `Kitchen` и `Cashier` (Mediator) готовят и оплачивают блюдо. Меню собрано как Composite с Decorator, а отчёт по ценам считает Visitor.
- **Новости.** Глашатай (Observer) объявляет события через Bridge: доска или бард.
- **Правила.** Interpreter отбирает гостей по правилу вроде `RACE Гном OR (HUNGER_ABOVE 60 AND GOLD_BELOW 30)`.
- **Очередь.** Iterator обходит гостей, в том числе только самых голодных.

## Игровая логика

- У каждой расы свой предел голода: человек 100, эльф 70, гном 150, орк 200. Каждый день голод растёт. Если дошёл до предела, гость уходит.
- Одна тарелка кормит на `plate.getSize()` единиц еды и стоит `plate.getCost()` золота (глиняная: 20 и 10, серебряная: 40 и 25).
- Если после тарелки гость наелся досыта, он расплачивается всем своим золотом и уходит. Иначе платит цену тарелки и садится за стол.
- Если золота на тарелку не хватает, гостя выгоняют.
- Когда все столы заняты, автоматически наступает новый день.

## Тесты

Тесты лежат в `src/test/java/tavern` и повторяют структуру пакетов. Всего 21 тестовый класс, 80 проверок: на каждый паттерн по несколько сценариев, плюс механика таверны (кормление, смена дня, отмена команд).

Важное замечание: `RaceFactory` кэширует расы по названию. Поэтому в тестах для «выдуманных» рас используются уникальные названия (например, `ТестГном`), чтобы не ломать настоящие расы Человек, Эльф, Гном и Орк.

## Структура проекта

```
TavernGoF
  pom.xml                    настройки Maven и JUnit 5
  README.md                  этот файл
  example_output.txt         пример вывода программы
  src/main/java/tavern
    Main.java                сценарий из 19 шагов
    commands/                Command
    config/                  Builder
    core/                    Singleton (плюс Memento, Observer, Strategy как участник)
    door/                    Chain of Responsibility
    facade/                  Facade
    guests/                  Factory Method, State (подпапка state), Memento гостя
    hall/                    Abstract Factory, Prototype
    menu/                    Composite, Decorator (подпапка decorators)
    news/                    Bridge
    observer/                Observer
    pricing/                 Strategy
    queue/                   Iterator
    races/                   Flyweight
    routine/                 Template Method
    rules/                   Interpreter
    service/                 Mediator
    storage/                 Proxy
    supply/                  Adapter
    visitor/                 Visitor
  src/test/java/tavern       тесты по тем же пакетам
```
