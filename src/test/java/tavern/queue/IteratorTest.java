package tavern.queue;

import org.junit.jupiter.api.Test;

import tavern.guests.Guest;
import tavern.races.RaceFactory;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IteratorTest {

    private Guest guest(String name, int hunger) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, 10, 30);
    }

    private List<Guest> guests() {
        List<Guest> list = new ArrayList<>();
        list.add(guest("Сытый", 10));
        list.add(guest("Голодный", 80));
        list.add(guest("Средний", 40));
        list.add(guest("Очень голодный", 95));
        return list;
    }

    @Test
    void iteratesAllInOrder() {
        GuestIterator<Guest> iterator = new GuestQueue(guests()).iterator();
        List<String> names = new ArrayList<>();
        while (iterator.hasNext()) {
            names.add(iterator.next().getName());
        }

        assertEquals(4, names.size());
        assertEquals("Сытый", names.get(0));
        assertEquals("Очень голодный", names.get(3));
    }

    @Test
    void hungryIteratorSkipsSatedGuests() {
        GuestIterator<Guest> iterator = new GuestQueue(guests()).hungryIterator(50);
        List<String> names = new ArrayList<>();
        while (iterator.hasNext()) {
            names.add(iterator.next().getName());
        }

        assertEquals(2, names.size());
        assertEquals("Голодный", names.get(0));
        assertEquals("Очень голодный", names.get(1));
    }

    @Test
    void emptyQueueHasNothing() {
        assertFalse(new GuestQueue(new ArrayList<>()).iterator().hasNext());
        assertFalse(new GuestQueue(new ArrayList<>()).hungryIterator(10).hasNext());
    }

}
