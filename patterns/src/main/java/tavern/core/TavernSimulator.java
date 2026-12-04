package tavern.core;

import tavern.config.TavernConfig;
import tavern.guests.Guest;
import tavern.guests.GuestSpawner;
import tavern.hall.Plate;
import tavern.hall.Table;
import tavern.observer.TavernObserver;
import tavern.pricing.PricingStrategy;
import tavern.pricing.StandardPricing;
import tavern.routine.DayRoutine;
import tavern.routine.NormalDay;
import tavern.storage.RealStorage;
import tavern.storage.Storage;
import tavern.supply.FarmSupplier;
import tavern.supply.FoodSupplier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Единственная таверна с золотом, складом, столами и гостями.
 * [Singleton] один экземпляр на всю программу.
 * [Observer: Subject] оповещает наблюдателей о событиях.
 * [Strategy: Context] цена тарелки считается выбранной стратегией.
 * [Memento: Originator] умеет сохранять и восстанавливать своё состояние.
 */
public class TavernSimulator {
    private static TavernSimulator instance;

    private int gold;
    private RealStorage storage = new RealStorage(0);
    private int freeTables;
    private int day;
    private Plate plate;
    private final List<Table> tables = new ArrayList<>();
    private final List<Guest> guests = new ArrayList<>();
    private final List<TavernObserver> observers = new ArrayList<>();
    private PricingStrategy pricing = new StandardPricing();
    private FoodSupplier supplier = new FarmSupplier(80);
    private Random random = new Random(42);
    private GuestSpawner spawner = new GuestSpawner(random);
    private final DayRoutine defaultRoutine = new NormalDay();

    private TavernSimulator() {
        System.out.println("[Singleton] Создана единственная таверна");
    }

    public static synchronized TavernSimulator getInstance() {
        if (instance == null) {
            instance = new TavernSimulator();
        }
        return instance;
    }

    public void open(TavernConfig config) {
        random = new Random(config.getSeed());
        spawner = new GuestSpawner(random);
        gold = config.getStartGold();
        storage = new RealStorage(config.getStartFood());
        plate = config.getHall().createPlate();
        tables.clear();
        for (int i = 1; i <= config.getTableCount(); i++) {
            tables.add(config.getHall().createTable("Стол номер " + i));
        }
        freeTables = tables.size();
        guests.clear();
        observers.clear();
        pricing = new StandardPricing();
        supplier = new FarmSupplier(config.getFoodGrow());
        day = 1;
        System.out.println("Таверна открыта: " + config.getHall().getHallName() + ", столов " + tables.size()
                + ", тарелка: " + plate.getName() + " (еды " + plate.getSize() + ", цена " + plate.getCost() + ")");
        for (int i = 0; i < config.getStartGuests(); i++) {
            guests.add(spawner.spawnRandom());
        }
    }

    // ---- Observer ----
    public void addObserver(TavernObserver observer) { observers.add(observer); }

    public void notifyObservers(String event) {
        for (TavernObserver observer : observers) {
            observer.update(event);
        }
    }

    // ---- состояние таверны ----
    public int getGold() { return gold; }

    public void addGold(int amount) { gold = gold + amount; }

    public Storage getStorage() { return storage; }

    public int getFoodAmount() { return storage.getAmount(); }

    public int getFreeTables() { return freeTables; }

    public int getAllTables() { return tables.size(); }

    public int getDay() { return day; }

    public Plate getPlate() { return plate; }

    public Random getRandom() { return random; }

    public List<Guest> getGuests() { return Collections.unmodifiableList(guests); }

    public List<Guest> getGuestsCopy() { return new ArrayList<>(guests); }

    public void addTable(Table table) {
        tables.add(table);
        freeTables++;
        System.out.println("Таверна: добавлен стол " + table);
    }

    // ---- Strategy ----
    public void setPricing(PricingStrategy pricing) {
        this.pricing = pricing;
        System.out.println("[Strategy] Выбран способ расчёта цены: " + pricing.getName());
    }

    public int getPlateCostFor(Guest guest) {
        return pricing.priceFor(guest, plate.getCost());
    }

    // ---- Adapter ----
    public void setSupplier(FoodSupplier supplier) {
        this.supplier = supplier;
        System.out.println("Таверна: новый поставщик еды: " + supplier.getName());
    }

    public void restock() {
        int amount = supplier.supply();
        storage.add(amount);
        System.out.println("Таверна: склад пополнен поставщиком (" + supplier.getName() + ") на " + amount
                + " единиц, теперь еды " + storage.getAmount());
        notifyObservers("Склад пополнен на " + amount + " единиц");
    }

    // ---- гости ----
    public void addGuest(Guest guest) {
        guests.add(guest);
    }

    public void spawnGuest() {
        Guest guest = spawner.spawnRandom();
        guests.add(guest);
        notifyObservers("В таверну пришёл гость " + guest.getName());
    }

    public void expelGuest(Guest guest) {
        removeGuest(guest, "выгнан");
    }

    private void removeGuest(Guest guest, String reason) {
        if (guest == null) {
            return;
        }
        guest.leave();
        guests.remove(guest);
        notifyObservers("Гость " + guest.getName() + " покинул таверну: " + reason);
    }

    public boolean feedGuest(Guest guest) {
        if (guest == null || !guest.canBeFed()) {
            System.out.println("Таверна: этого гостя сейчас нельзя накормить");
            return false;
        }
        if (freeTables <= 0) {
            System.out.println("Таверна: свободных столов нет");
            return false;
        }
        if (storage.getAmount() <= 0) {
            System.out.println("Таверна: на складе нет еды");
            return false;
        }
        int portion = Math.min(plate.getSize(), Math.min(storage.getAmount(), guest.getHunger()));
        int price = getPlateCostFor(guest);

        if (guest.getHunger() - portion <= 0) {
            System.out.println("Таверна: " + guest.getName() + " наелся и расплатился всем золотом: " + guest.getGold());
            gold = gold + guest.getGold();
            guest.setGold(0);
            guest.setHunger(0);
            storage.take(portion);
            freeTables--;
            removeGuest(guest, "ушёл сытым");
        } else {
            if (guest.getGold() < price) {
                System.out.println("Таверна: у гостя " + guest.getName() + " не хватает золота на тарелку (нужно "
                        + price + "), его выгоняют");
                removeGuest(guest, "не смог заплатить");
                return false;
            }
            guest.setHunger(guest.getHunger() - portion);
            guest.pay(price);
            gold = gold + price;
            storage.take(portion);
            freeTables--;
            guest.sitDown();
            System.out.println("Таверна: " + guest.getName() + " съел порцию " + portion + " и заплатил " + price);
            notifyObservers("Гость " + guest.getName() + " накормлен, заплатил " + price);
        }

        if (freeTables <= 0) {
            System.out.println("Таверна: все столы заняты, наступает новый день");
            runNextDay(defaultRoutine);
        }
        return true;
    }

    // ---- Template Method ----
    public void runNextDay(DayRoutine routine) {
        routine.run(this);
    }

    public void advanceDay() {
        day++;
        freeTables = tables.size();
        notifyObservers("Наступил день " + day);
    }

    // ---- Memento ----
    public Memento save() {
        List<Guest> savedGuests = new ArrayList<>(guests);
        List<Guest.Memento> savedStates = new ArrayList<>();
        for (Guest guest : guests) {
            savedStates.add(guest.save());
        }
        System.out.println("[Memento] Состояние таверны сохранено: день " + day + ", золото " + gold
                + ", еды " + storage.getAmount() + ", гостей " + guests.size());
        return new Memento(gold, storage.getAmount(), freeTables, day, savedGuests, savedStates);
    }

    public void restore(Memento memento) {
        gold = memento.gold;
        storage.setAmount(memento.food);
        freeTables = memento.freeTables;
        day = memento.day;
        guests.clear();
        guests.addAll(memento.guests);
        for (int i = 0; i < guests.size(); i++) {
            guests.get(i).restore(memento.guestStates.get(i));
        }
        System.out.println("[Memento] Состояние таверны восстановлено: день " + day + ", золото " + gold
                + ", еды " + storage.getAmount() + ", гостей " + guests.size());
    }

    /** [Memento: Memento] снимок таверны вместе со снимками всех гостей. */
    public static class Memento {
        private final int gold;
        private final int food;
        private final int freeTables;
        private final int day;
        private final List<Guest> guests;
        private final List<Guest.Memento> guestStates;

        private Memento(int gold, int food, int freeTables, int day, List<Guest> guests, List<Guest.Memento> guestStates) {
            this.gold = gold;
            this.food = food;
            this.freeTables = freeTables;
            this.day = day;
            this.guests = guests;
            this.guestStates = guestStates;
        }
    }
}
