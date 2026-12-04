package tavern.routine;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import static org.junit.jupiter.api.Assertions.*;

class TemplateMethodTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    @Test
    void normalDayAddsOneGuestAndRestocks() {
        TavernSimulator tavern = open(3, 100);
        tavern.addGuest(guest("Иван", 10, 45));

        new NormalDay().run(tavern);

        assertEquals(2, tavern.getDay());
        assertEquals(2, tavern.getGuests().size());
        assertEquals(180, tavern.getFoodAmount());
    }

    @Test
    void festivalDayAddsThreeGuestsAndRestocksTwice() {
        TavernSimulator tavern = open(3, 100);
        tavern.addGuest(guest("Иван", 10, 45));

        new FestivalDay().run(tavern);

        assertEquals(2, tavern.getDay());
        assertEquals(4, tavern.getGuests().size());
        assertEquals(260, tavern.getFoodAmount());
    }

    @Test
    void newDayFreesTablesAndWakesGuests() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);
        tavern.feedGuest(guest);
        assertEquals(2, tavern.getFreeTables());

        new NormalDay().run(tavern);

        assertEquals(3, tavern.getFreeTables());
        assertEquals("ОЖИДАЕТ", guest.getStateName());
    }

    @Test
    void hungerGrowsEachDay() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 10, 45);
        tavern.addGuest(guest);

        new NormalDay().run(tavern);

        assertTrue(guest.getHunger() >= 12 && guest.getHunger() < 18);
    }

    @Test
    void tooHungryGuestLeaves() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Голодающий", 99, 45);
        tavern.addGuest(guest);

        new NormalDay().run(tavern);

        assertEquals("УШЁЛ", guest.getStateName());
    }

}
