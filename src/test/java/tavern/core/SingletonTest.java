package tavern.core;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;

import static org.junit.jupiter.api.Assertions.*;

class SingletonTest {

    @Test
    void returnsSameInstance() {
        assertSame(TavernSimulator.getInstance(), TavernSimulator.getInstance());
    }

    @Test
    void openResetsState() {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(77).food(33).tables(2).startGuests(0).build());

        assertEquals(77, tavern.getGold());
        assertEquals(33, tavern.getFoodAmount());
        assertEquals(2, tavern.getAllTables());
        assertEquals(2, tavern.getFreeTables());
        assertEquals(1, tavern.getDay());
        assertEquals(0, tavern.getGuests().size());
    }

    @Test
    void startGuestsAreCreated() {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().startGuests(4).seed(42).build());

        assertEquals(4, tavern.getGuests().size());
    }

}
