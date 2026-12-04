package tavern.pricing;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.races.RaceFactory;

import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {

    private Guest guest(int gold) {
        return new Guest("Тест", RaceFactory.getRace("Человек", 100, 18, 60), 50, gold, 30);
    }

    @Test
    void standardKeepsPrice() {
        assertEquals(10, new StandardPricing().priceFor(guest(50), 10));
    }

    @Test
    void happyHourHalvesPrice() {
        assertEquals(5, new HappyHourPricing().priceFor(guest(50), 10));
        assertEquals(1, new HappyHourPricing().priceFor(guest(50), 1));
    }

    @Test
    void richGuestPaysDouble() {
        assertEquals(20, new RichGuestPricing().priceFor(guest(80), 10));
        assertEquals(10, new RichGuestPricing().priceFor(guest(50), 10));
    }

    @Test
    void tavernUsesSelectedStrategy() {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().startGuests(0).build());
        Guest guest = guest(80);

        assertEquals(10, tavern.getPlateCostFor(guest));
        tavern.setPricing(new HappyHourPricing());
        assertEquals(5, tavern.getPlateCostFor(guest));
        tavern.setPricing(new RichGuestPricing());
        assertEquals(20, tavern.getPlateCostFor(guest));
    }

}
