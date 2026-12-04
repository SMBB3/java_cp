package tavern.facade;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import tavern.door.DoorCheck;
import tavern.door.FoodInStockCheck;
import tavern.door.FreeTableCheck;
import tavern.door.GoldCheck;
import tavern.door.NotSittingCheck;
import tavern.menu.Dish;
import tavern.service.Cashier;
import tavern.service.HeadWaiter;
import tavern.service.Kitchen;
import tavern.service.Waiter;

import static org.junit.jupiter.api.Assertions.*;

class FacadeTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    private TavernFacade facade(TavernSimulator tavern) {
        DoorCheck door = new NotSittingCheck();
        door.linkWith(new FreeTableCheck()).linkWith(new FoodInStockCheck()).linkWith(new GoldCheck());
        Waiter waiter = new Waiter();
        new HeadWaiter().register(waiter, new Kitchen(), new Cashier(tavern));
        return new TavernFacade(tavern, door, waiter);
    }

    @Test
    void serveFeedsGoodGuest() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        assertTrue(facade(tavern).serve(guest));

        assertEquals(60, tavern.getGold());
        assertEquals("ЗА СТОЛОМ", guest.getStateName());
    }

    @Test
    void serveRefusesSecondTime() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);
        TavernFacade facade = facade(tavern);

        facade.serve(guest);

        assertFalse(facade.serve(guest));
        assertEquals(60, tavern.getGold());
    }

    @Test
    void servePoorGuestRefusedWithoutChanges() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Бедняк", 60, 3);
        tavern.addGuest(guest);

        assertFalse(facade(tavern).serve(guest));

        assertEquals(50, tavern.getGold());
        assertEquals(100, tavern.getFoodAmount());
        assertEquals("ОЖИДАЕТ", guest.getStateName());
    }

    @Test
    void orderFromMenuGoesThroughWaiter() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Артём", 70, 40);
        tavern.addGuest(guest);

        facade(tavern).orderFromMenu(guest, new Dish("Обед", 20, 60));

        assertEquals(10, guest.getHunger());
        assertEquals(70, tavern.getGold());
    }

}
