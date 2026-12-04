package tavern;

import tavern.commands.Command;
import tavern.commands.ExpelGuestCommand;
import tavern.commands.FeedGuestCommand;
import tavern.commands.NextDayCommand;
import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.door.DoorCheck;
import tavern.door.FoodInStockCheck;
import tavern.door.FreeTableCheck;
import tavern.door.GoldCheck;
import tavern.door.NotSittingCheck;
import tavern.facade.TavernFacade;
import tavern.guests.DwarfGuestCreator;
import tavern.guests.Guest;
import tavern.guests.GuestCreator;
import tavern.hall.CommonHallFactory;
import tavern.hall.HallFactory;
import tavern.hall.Plate;
import tavern.hall.RoyalHallFactory;
import tavern.hall.Table;
import tavern.menu.Dish;
import tavern.menu.DishSet;
import tavern.menu.MenuItem;
import tavern.menu.decorators.ExtraPortionDecorator;
import tavern.menu.decorators.SpicedDecorator;
import tavern.news.Announcement;
import tavern.news.BardChannel;
import tavern.news.BoardChannel;
import tavern.news.FullAnnouncement;
import tavern.news.ShortAnnouncement;
import tavern.observer.AccountantObserver;
import tavern.observer.AnnouncerObserver;
import tavern.pricing.HappyHourPricing;
import tavern.pricing.RichGuestPricing;
import tavern.pricing.StandardPricing;
import tavern.queue.GuestIterator;
import tavern.queue.GuestQueue;
import tavern.races.RaceFactory;
import tavern.races.RaceType;
import tavern.routine.FestivalDay;
import tavern.routine.NormalDay;
import tavern.rules.AndExpression;
import tavern.rules.GoldBelowExpression;
import tavern.rules.GuestExpression;
import tavern.rules.HungerAboveExpression;
import tavern.rules.OrExpression;
import tavern.rules.RaceIsExpression;
import tavern.service.Cashier;
import tavern.service.HeadWaiter;
import tavern.service.Kitchen;
import tavern.service.Waiter;
import tavern.storage.Storage;
import tavern.storage.StorageProxy;
import tavern.supply.BreweryAdapter;
import tavern.supply.DwarvenBrewery;
import tavern.supply.FarmSupplier;
import tavern.visitor.PriceReportVisitor;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в таверну 'Весёлый гном'!\n");

        // 1. Singleton (Одиночка)
        System.out.println("--- Шаг 1: Единственная таверна (Singleton) ---");
        TavernSimulator tavern = TavernSimulator.getInstance();
        System.out.println("Второй вызов возвращает ту же таверну? " + (tavern == TavernSimulator.getInstance()));

        // 2. Abstract Factory (Абстрактная фабрика)
        System.out.println("\n--- Шаг 2: Обстановка зала (Abstract Factory) ---");
        HallFactory common = new CommonHallFactory();
        HallFactory royal = new RoyalHallFactory();
        Table commonTable = common.createTable("Стол у окна");
        Plate commonPlate = common.createPlate();
        Table royalTable = royal.createTable("Стол для знати");
        Plate royalPlate = royal.createPlate();
        System.out.println("Общий зал: " + commonTable + ", " + commonPlate.getName()
                + " (еды " + commonPlate.getSize() + ", цена " + commonPlate.getCost() + ")");
        System.out.println("Королевский зал: " + royalTable + ", " + royalPlate.getName()
                + " (еды " + royalPlate.getSize() + ", цена " + royalPlate.getCost() + ")");

        // 3. Prototype (Прототип)
        System.out.println("\n--- Шаг 3: Копия стола для расширения зала (Prototype) ---");
        Table fireplaceTable = commonTable.clone();
        fireplaceTable.setName("Стол у камина");
        fireplaceTable.getSeats().get(0).setNumber(99);
        System.out.println("Оригинал: " + commonTable + ", номер первого места " + commonTable.getSeats().get(0).getNumber());
        System.out.println("Копия:    " + fireplaceTable + ", номер первого места " + fireplaceTable.getSeats().get(0).getNumber());

        // 4. Builder (Строитель)
        System.out.println("\n--- Шаг 4: Настройка и открытие таверны (Builder) ---");
        TavernConfig config = new TavernConfig.Builder()
                .gold(50)
                .food(100)
                .tables(3)
                .foodGrow(80)
                .startGuests(4)
                .seed(42)
                .hall(common)
                .build();
        tavern.open(config);

        // 5. Flyweight (Легковес)
        System.out.println("\n--- Шаг 5: Типы рас в памяти (Flyweight) ---");
        RaceType human = RaceFactory.getRace("Человек", 100, 18, 60);
        RaceType humanAgain = RaceFactory.getRace("Человек", 100, 18, 60);
        System.out.println("Один и тот же объект расы Человек? " + (human == humanAgain));
        System.out.println("Типов рас создано: " + RaceFactory.getCreatedCount() + ", гостей в таверне: " + tavern.getGuests().size());

        // 6. Factory Method (Фабричный метод)
        System.out.println("\n--- Шаг 6: Новый гость от создателя гномов (Factory Method) ---");
        GuestCreator dwarfCreator = new DwarfGuestCreator(new Random(7));
        Guest dwarf = dwarfCreator.spawn();
        tavern.addGuest(dwarf);

        // 7. State (Состояние)
        System.out.println("\n--- Шаг 7: Состояния гостя (State) ---");
        System.out.println("Гость: " + dwarf);
        dwarf.sitDown();
        dwarf.sitDown();
        dwarf.wakeUp();
        System.out.println("Гость: " + dwarf);

        // 8. Proxy (Заместитель)
        System.out.println("\n--- Шаг 8: Доступ к складу еды (Proxy) ---");
        Storage staffView = new StorageProxy(tavern.getStorage(), "STAFF");
        Storage guestView = new StorageProxy(tavern.getStorage(), "GUEST");
        System.out.println("На складе еды: " + guestView.getAmount());
        int stolen = guestView.take(30);
        System.out.println("Гость унёс еды: " + stolen);
        int taken = staffView.take(10);
        staffView.add(taken);
        System.out.println("Персонал взял и вернул " + taken + ", на складе еды: " + staffView.getAmount());

        // 9. Adapter (Адаптер)
        System.out.println("\n--- Шаг 9: Поставка от гномьей пивоварни (Adapter) ---");
        tavern.setSupplier(new BreweryAdapter(new DwarvenBrewery()));
        tavern.restock();
        tavern.setSupplier(new FarmSupplier(config.getFoodGrow()));

        // 10. Strategy (Стратегия)
        System.out.println("\n--- Шаг 10: Цена тарелки для гостя (Strategy) ---");
        System.out.println("Гость " + dwarf.getName() + ", золота " + dwarf.getGold());
        System.out.println("Обычная цена: " + tavern.getPlateCostFor(dwarf));
        tavern.setPricing(new HappyHourPricing());
        System.out.println("Цена в счастливый час: " + tavern.getPlateCostFor(dwarf));
        tavern.setPricing(new RichGuestPricing());
        System.out.println("Цена для богатых: " + tavern.getPlateCostFor(dwarf));
        tavern.setPricing(new StandardPricing());

        // 11. Composite (Компоновщик) + Decorator (Декоратор) + Visitor (Посетитель)
        System.out.println("\n--- Шаг 11: Меню (Composite + Decorator + Visitor) ---");
        MenuItem porridge = new Dish("Овсяная каша", 5, 15);
        MenuItem roast = new Dish("Жаркое", 12, 40);
        MenuItem ale = new Dish("Эль", 6, 5);
        DishSet travelerLunch = new DishSet("Обед путника");
        travelerLunch.addItem(porridge);
        travelerLunch.addItem(roast);
        travelerLunch.addItem(ale);
        System.out.println(travelerLunch.getName() + ": цена " + travelerLunch.getPrice()
                + ", сытность " + travelerLunch.getFoodUnits());
        MenuItem bigSpicyRoast = new SpicedDecorator(new ExtraPortionDecorator(roast));
        System.out.println(bigSpicyRoast.getName() + ": цена " + bigSpicyRoast.getPrice()
                + ", сытность " + bigSpicyRoast.getFoodUnits());
        DishSet feast = new DishSet("Пир");
        feast.addItem(travelerLunch);
        feast.addItem(bigSpicyRoast);
        PriceReportVisitor report = new PriceReportVisitor();
        feast.accept(report);
        System.out.println("Отчёт по пиру: блюд " + report.getDishCount() + ", наборов " + report.getSetCount()
                + ", цена отдельных позиций " + report.getTotalPrice() + ", сытность " + report.getTotalFoodUnits());

        // 12. Bridge (Мост)
        System.out.println("\n--- Шаг 12: Объявления для гостей (Bridge) ---");
        Announcement boardNews = new ShortAnnouncement(new BoardChannel());
        Announcement bardNews = new FullAnnouncement(new BardChannel());
        boardNews.announce("Сегодня счастливый час.");
        bardNews.announce("Сегодня счастливый час.");

        // 13. Observer (Наблюдатель)
        System.out.println("\n--- Шаг 13: Подписка на события таверны (Observer) ---");
        AccountantObserver accountant = new AccountantObserver();
        tavern.addObserver(accountant);
        tavern.addObserver(new AnnouncerObserver(boardNews));
        tavern.notifyObservers("Таверна открыта для гостей");

        // 14. Chain of Responsibility (Цепочка обязанностей)
        System.out.println("\n--- Шаг 14: Проверки на входе (Chain of Responsibility) ---");
        DoorCheck door = new NotSittingCheck();
        door.linkWith(new FreeTableCheck())
                .linkWith(new FoodInStockCheck())
                .linkWith(new GoldCheck());
        Guest poorMan = new Guest("Бедняк Ян", human, 40, 3, 30);
        System.out.println("Гном " + dwarf.getName() + " проходит? " + door.check(dwarf, tavern));
        System.out.println("Бедняк проходит? " + door.check(poorMan, tavern));

        // 15. Mediator (Посредник)
        System.out.println("\n--- Шаг 15: Заказ из меню через официанта (Mediator) ---");
        Waiter waiter = new Waiter();
        Kitchen kitchen = new Kitchen();
        Cashier cashier = new Cashier(tavern);
        HeadWaiter headWaiter = new HeadWaiter();
        headWaiter.register(waiter, kitchen, cashier);
        Guest merchant = new Guest("Торговец Артём", human, 70, 40, 35);
        tavern.addGuest(merchant);
        waiter.takeOrder(merchant, travelerLunch);
        waiter.takeOrder(poorMan, bigSpicyRoast);

        // 16. Facade (Фасад) + Command (Команда) + State + Memento (Снимок)
        System.out.println("\n--- Шаг 16: Кормление через фасад и отмена (Facade + Command + Memento) ---");
        TavernFacade facade = new TavernFacade(tavern, door, waiter);
        Guest ivan = new Guest("Иван", human, 60, 45, 30);
        tavern.addGuest(ivan);
        facade.serve(ivan);
        System.out.println("Повторная попытка накормить того же гостя:");
        facade.serve(ivan);
        RaceType orc = RaceFactory.getRace("Орк", 200, 15, 80);
        Guest orcGuest = new Guest("Grosh", orc, 120, 80, 25);
        tavern.addGuest(orcGuest);
        Command feedOrc = new FeedGuestCommand(tavern, orcGuest);
        feedOrc.execute();
        System.out.println("После команды: " + orcGuest + ", золото таверны " + tavern.getGold());
        feedOrc.undo();
        System.out.println("После отмены: " + orcGuest + ", золото таверны " + tavern.getGold());
        Command expelOrc = new ExpelGuestCommand(tavern, orcGuest);
        expelOrc.execute();
        expelOrc.undo();
        System.out.println("Гость вернулся: " + orcGuest);

        // 17. Template Method (Шаблонный метод)
        System.out.println("\n--- Шаг 17: Смена дней (Template Method) ---");
        Command nextDay = new NextDayCommand(tavern, new NormalDay());
        nextDay.execute();
        tavern.runNextDay(new FestivalDay());

        // 18. Interpreter (Интерпретатор)
        System.out.println("\n--- Шаг 18: Правило для гостей (Interpreter) ---");
        GuestExpression rule = new OrExpression(
                new RaceIsExpression("Гном"),
                new AndExpression(new HungerAboveExpression(60), new GoldBelowExpression(30)));
        System.out.println("Правило: RACE Гном OR (HUNGER_ABOVE 60 AND GOLD_BELOW 30)");
        for (Guest guest : tavern.getGuestsCopy()) {
            System.out.println(guest.getName() + " (" + guest.getRace() + ") подходит под правило? " + rule.interpret(guest));
        }

        // 19. Iterator (Итератор)
        System.out.println("\n--- Шаг 19: Очередь гостей (Iterator) ---");
        GuestQueue queue = new GuestQueue(tavern.getGuests());
        GuestIterator<Guest> all = queue.iterator();
        System.out.println("Все гости по порядку:");
        while (all.hasNext()) {
            System.out.println("  " + all.next());
        }
        GuestIterator<Guest> hungry = queue.hungryIterator(50);
        System.out.println("Только очень голодные (больше 50 процентов предела):");
        while (hungry.hasNext()) {
            System.out.println("  " + hungry.next().getName());
        }

        System.out.println();
        facade.printReport();
        System.out.println("Бухгалтер записал событий: " + accountant.getBook().size());
        System.out.println("Спасибо, что заглянули в таверну 'Весёлый гном'!");
    }
}
