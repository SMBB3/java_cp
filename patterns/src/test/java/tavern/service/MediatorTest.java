package tavern.service;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import tavern.menu.Dish;

import static org.junit.jupiter.api.Assertions.*;

class MediatorTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    private Waiter setup(TavernSimulator tavern) {
        Waiter waiter = new Waiter();
        new HeadWaiter().register(waiter, new Kitchen(), new Cashier(tavern));
        return waiter;
    }

    @Test
    void paidOrderFeedsGuestAndFillsTreasury() {
        TavernSimulator tavern = open(3, 100);
        Waiter waiter = setup(tavern);
        Guest guest = guest("Артём", 70, 40);

        waiter.takeOrder(guest, new Dish("Обед", 20, 60));

        assertEquals(10, guest.getHunger());
        assertEquals(20, guest.getGold());
        assertEquals(70, tavern.getGold());
    }

    @Test
    void orderWithoutMoneyIsRefused() {
        TavernSimulator tavern = open(3, 100);
        Waiter waiter = setup(tavern);
        Guest guest = guest("Бедняк", 70, 5);

        waiter.takeOrder(guest, new Dish("Обед", 20, 60));

        assertEquals(70, guest.getHunger());
        assertEquals(5, guest.getGold());
        assertEquals(50, tavern.getGold());
    }

    @Test
    void hungerNeverGoesBelowZero() {
        TavernSimulator tavern = open(3, 100);
        Waiter waiter = setup(tavern);
        Guest guest = guest("Артём", 10, 40);

        waiter.takeOrder(guest, new Dish("Пир", 20, 500));

        assertEquals(0, guest.getHunger());
    }

}
