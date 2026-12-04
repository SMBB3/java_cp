package tavern.commands;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import tavern.routine.NormalDay;

import static org.junit.jupiter.api.Assertions.*;

class CommandMementoTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    @Test
    void undoOfFeedRestoresEverything() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);
        Command command = new FeedGuestCommand(tavern, guest);

        command.execute();
        assertEquals(40, guest.getHunger());
        assertEquals(60, tavern.getGold());

        command.undo();
        assertEquals(60, guest.getHunger());
        assertEquals(45, guest.getGold());
        assertEquals(50, tavern.getGold());
        assertEquals(100, tavern.getFoodAmount());
        assertEquals(3, tavern.getFreeTables());
        assertEquals("ОЖИДАЕТ", guest.getStateName());
    }

    @Test
    void undoOfExpelBringsGuestBack() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);
        Command command = new ExpelGuestCommand(tavern, guest);

        command.execute();
        assertEquals(0, tavern.getGuests().size());

        command.undo();
        assertEquals(1, tavern.getGuests().size());
        assertEquals("ОЖИДАЕТ", guest.getStateName());
    }

    @Test
    void undoOfNextDayReturnsDay() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);
        Command command = new NextDayCommand(tavern, new NormalDay());

        command.execute();
        assertEquals(2, tavern.getDay());

        command.undo();
        assertEquals(1, tavern.getDay());
        assertEquals(100, tavern.getFoodAmount());
        assertEquals(1, tavern.getGuests().size());
        assertEquals(60, guest.getHunger());
    }

    @Test
    void tavernMementoRestoresGold() {
        TavernSimulator tavern = open(3, 100);
        TavernSimulator.Memento saved = tavern.save();

        tavern.addGold(500);
        tavern.restore(saved);

        assertEquals(50, tavern.getGold());
    }

}
