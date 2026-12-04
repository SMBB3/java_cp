package tavern.observer;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import tavern.news.ShortAnnouncement;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    @Test
    void observersReceiveFeedingEvent() {
        TavernSimulator tavern = open(3, 100);
        AccountantObserver accountant = new AccountantObserver();
        List<String> heard = new ArrayList<>();
        tavern.addObserver(accountant);
        tavern.addObserver(event -> heard.add(event));
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        tavern.feedGuest(guest);

        assertEquals(1, accountant.getBook().size());
        assertEquals(1, heard.size());
        assertTrue(heard.get(0).contains("накормлен"));
    }

    @Test
    void expelIsAnnounced() {
        TavernSimulator tavern = open(3, 100);
        List<String> heard = new ArrayList<>();
        tavern.addObserver(event -> heard.add(event));
        Guest guest = guest("Иван", 60, 45);
        tavern.addGuest(guest);

        tavern.expelGuest(guest);

        assertEquals(1, heard.size());
        assertTrue(heard.get(0).contains("покинул"));
    }

    @Test
    void announcerPassesEventToBridge() {
        List<String> published = new ArrayList<>();
        AnnouncerObserver announcer = new AnnouncerObserver(new ShortAnnouncement(text -> published.add(text)));

        announcer.update("Привет");

        assertEquals(1, published.size());
        assertEquals("Привет", published.get(0));
    }

}
