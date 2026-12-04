package tavern.core;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import static org.junit.jupiter.api.Assertions.*;

class SimulatorTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    @Test
    void feedingChargesGuestAndFeedsHim() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        assertTrue(tavern.feedGuest(guest));

        assertEquals(40, guest.getHunger());
        assertEquals(35, guest.getGold());
        assertEquals(60, tavern.getGold());
        assertEquals(80, tavern.getFoodAmount());
        assertEquals(2, tavern.getFreeTables());
        assertEquals("ЗА СТОЛОМ", guest.getStateName());
    }

    @Test
    void satedGuestPaysAllGoldAndLeaves() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Сытый", 10, 30);
        tavern.addGuest(guest);

        tavern.feedGuest(guest);

        assertEquals(80, tavern.getGold());
        assertEquals(0, guest.getGold());
        assertEquals("УШЁЛ", guest.getStateName());
        assertEquals(0, tavern.getGuests().size());
        assertEquals(90, tavern.getFoodAmount());
    }

    @Test
    void poorGuestIsExpelled() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Бедняк", 60, 5);
        tavern.addGuest(guest);

        assertFalse(tavern.feedGuest(guest));

        assertEquals(50, tavern.getGold());
        assertEquals(100, tavern.getFoodAmount());
        assertEquals(3, tavern.getFreeTables());
        assertEquals("УШЁЛ", guest.getStateName());
        assertEquals(0, tavern.getGuests().size());
    }

    @Test
    void sittingGuestCannotBeFedTwice() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 80, 90);
        tavern.addGuest(guest);

        assertTrue(tavern.feedGuest(guest));
        assertFalse(tavern.feedGuest(guest));
        assertEquals(2, tavern.getFreeTables());
    }

    @Test
    void emptyStorageStopsFeeding() {
        TavernSimulator tavern = open(3, 0);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        assertFalse(tavern.feedGuest(guest));
        assertEquals(50, tavern.getGold());
    }

    @Test
    void lastTableStartsNextDay() {
        TavernSimulator tavern = open(1, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        tavern.feedGuest(guest);

        assertEquals(2, tavern.getDay());
        assertEquals(1, tavern.getFreeTables());
        assertEquals(2, tavern.getGuests().size());
        assertEquals("ОЖИДАЕТ", guest.getStateName());
    }

    @Test
    void expelRemovesGuest() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        tavern.expelGuest(guest);

        assertEquals(0, tavern.getGuests().size());
        assertEquals("УШЁЛ", guest.getStateName());
    }

}
