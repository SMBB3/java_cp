package tavern.races;

import org.junit.jupiter.api.Test;

import tavern.guests.Guest;

import static org.junit.jupiter.api.Assertions.*;

class FlyweightTest {

    @Test
    void sameTitleGivesSameObject() {
        RaceType first = RaceFactory.getRace("ТестРаса1", 100, 10, 50);
        RaceType second = RaceFactory.getRace("ТестРаса1", 100, 10, 50);

        assertSame(first, second);
    }

    @Test
    void differentTitlesGiveDifferentObjects() {
        RaceType first = RaceFactory.getRace("ТестРаса2", 100, 10, 50);
        RaceType second = RaceFactory.getRace("ТестРаса3", 100, 10, 50);

        assertNotSame(first, second);
    }

    @Test
    void repeatedRequestDoesNotIncreaseCount() {
        RaceFactory.getRace("ТестРаса4", 100, 10, 50);
        int before = RaceFactory.getCreatedCount();
        RaceFactory.getRace("ТестРаса4", 100, 10, 50);

        assertEquals(before, RaceFactory.getCreatedCount());
    }

    @Test
    void guestsOfSameRaceShareRaceObject() {
        RaceType race = RaceFactory.getRace("ТестРаса5", 100, 10, 50);
        Guest first = new Guest("Первый", race, 10, 10, 20);
        Guest second = new Guest("Второй", race, 50, 90, 30);

        assertSame(first.getRace(), second.getRace());
    }

}
