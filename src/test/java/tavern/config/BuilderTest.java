package tavern.config;

import org.junit.jupiter.api.Test;

import tavern.hall.RoyalHallFactory;

import static org.junit.jupiter.api.Assertions.*;

class BuilderTest {

    @Test
    void defaultsAreUsed() {
        TavernConfig config = new TavernConfig.Builder().build();

        assertEquals(50, config.getStartGold());
        assertEquals(100, config.getStartFood());
        assertEquals(3, config.getTableCount());
        assertEquals(80, config.getFoodGrow());
        assertEquals(4, config.getStartGuests());
    }

    @Test
    void customValuesAreStored() {
        TavernConfig config = new TavernConfig.Builder()
                .gold(10).food(20).tables(5).foodGrow(30).startGuests(0).seed(7)
                .hall(new RoyalHallFactory())
                .build();

        assertEquals(10, config.getStartGold());
        assertEquals(20, config.getStartFood());
        assertEquals(5, config.getTableCount());
        assertEquals(30, config.getFoodGrow());
        assertEquals(0, config.getStartGuests());
        assertEquals(7L, config.getSeed());
        assertEquals("королевский зал", config.getHall().getHallName());
    }

    @Test
    void zeroTablesAreRejected() {
        assertThrows(IllegalStateException.class, () -> new TavernConfig.Builder().tables(0).build());
    }

}
