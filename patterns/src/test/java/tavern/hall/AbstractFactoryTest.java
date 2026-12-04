package tavern.hall;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AbstractFactoryTest {

    @Test
    void commonHallCreatesWoodenTableAndClayPlate() {
        HallFactory hall = new CommonHallFactory();

        assertTrue(hall.createTable("Стол") instanceof WoodenTable);
        assertTrue(hall.createPlate() instanceof ClayPlate);
        assertEquals(20, hall.createPlate().getSize());
        assertEquals(10, hall.createPlate().getCost());
    }

    @Test
    void royalHallCreatesOakTableAndSilverPlate() {
        HallFactory hall = new RoyalHallFactory();

        assertTrue(hall.createTable("Стол") instanceof OakTable);
        assertTrue(hall.createPlate() instanceof SilverPlate);
        assertEquals(40, hall.createPlate().getSize());
        assertEquals(25, hall.createPlate().getCost());
    }

    @Test
    void tablesHaveDifferentSeatCount() {
        assertEquals(4, new CommonHallFactory().createTable("Стол").getSeats().size());
        assertEquals(6, new RoyalHallFactory().createTable("Стол").getSeats().size());
    }

}
