package tavern.guests;

import org.junit.jupiter.api.Test;

import tavern.races.RaceFactory;

import static org.junit.jupiter.api.Assertions.*;

class StateTest {

    private Guest guest() {
        return new Guest("Тест", RaceFactory.getRace("Человек", 100, 18, 60), 50, 50, 30);
    }

    @Test
    void newGuestIsWaitingAndCanBeFed() {
        Guest guest = guest();

        assertEquals("ОЖИДАЕТ", guest.getStateName());
        assertTrue(guest.canBeFed());
    }

    @Test
    void sittingGuestCannotBeFed() {
        Guest guest = guest();
        guest.sitDown();

        assertEquals("ЗА СТОЛОМ", guest.getStateName());
        assertFalse(guest.canBeFed());
    }

    @Test
    void newDayReturnsGuestToWaiting() {
        Guest guest = guest();
        guest.sitDown();
        guest.wakeUp();

        assertEquals("ОЖИДАЕТ", guest.getStateName());
        assertTrue(guest.canBeFed());
    }

    @Test
    void goneGuestStaysGone() {
        Guest guest = guest();
        guest.leave();
        guest.sitDown();
        guest.wakeUp();

        assertEquals("УШЁЛ", guest.getStateName());
        assertFalse(guest.canBeFed());
    }

    @Test
    void mementoRestoresHungerGoldAndState() {
        Guest guest = guest();
        Guest.Memento saved = guest.save();

        guest.setHunger(0);
        guest.setGold(0);
        guest.leave();
        guest.restore(saved);

        assertEquals(50, guest.getHunger());
        assertEquals(50, guest.getGold());
        assertEquals("ОЖИДАЕТ", guest.getStateName());
    }

}
