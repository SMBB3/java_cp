package tavern.door;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import static org.junit.jupiter.api.Assertions.*;

class ChainTest {

    private TavernSimulator open(int tables, int food) {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().gold(50).food(food).tables(tables).foodGrow(80).startGuests(0).seed(1).build());
        return tavern;
    }

    private Guest guest(String name, int hunger, int gold) {
        return new Guest(name, RaceFactory.getRace("Человек", 100, 18, 60), hunger, gold, 30);
    }

    private DoorCheck chain() {
        DoorCheck first = new NotSittingCheck();
        first.linkWith(new FreeTableCheck()).linkWith(new FoodInStockCheck()).linkWith(new GoldCheck());
        return first;
    }

    @Test
    void normalGuestPasses() {
        TavernSimulator tavern = open(3, 100);

        assertTrue(chain().check(guest("Иван", 60, 45), tavern));
    }

    @Test
    void sittingGuestIsRefused() {
        TavernSimulator tavern = open(3, 100);
        Guest guest = guest("Иван", 60, 45);
        guest.sitDown();

        assertFalse(chain().check(guest, tavern));
    }

    @Test
    void freeTableCheckPassesWhileTablesRemain() {
        TavernSimulator tavern = open(2, 100);
        Guest first = guest("Первый", 60, 45);
        tavern.addGuest(first);
        tavern.feedGuest(first);

        assertEquals(1, tavern.getFreeTables());
        assertTrue(chain().check(guest("Второй", 60, 45), tavern));
    }

    @Test
    void emptyStorageIsRefused() {
        TavernSimulator tavern = open(3, 0);

        assertFalse(chain().check(guest("Иван", 60, 45), tavern));
    }

    @Test
    void poorGuestIsRefused() {
        TavernSimulator tavern = open(3, 100);

        assertFalse(chain().check(guest("Бедняк", 60, 3), tavern));
    }

}
