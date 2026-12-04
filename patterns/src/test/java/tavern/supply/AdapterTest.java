package tavern.supply;

import org.junit.jupiter.api.Test;

import tavern.config.TavernConfig;
import tavern.core.TavernSimulator;

import static org.junit.jupiter.api.Assertions.*;

class AdapterTest {

    @Test
    void adapterConvertsBarrelsToFood() {
        FoodSupplier supplier = new BreweryAdapter(new DwarvenBrewery());

        assertEquals(75, supplier.supply());
    }

    @Test
    void farmSuppliesFixedAmount() {
        assertEquals(80, new FarmSupplier(80).supply());
    }

    @Test
    void tavernUsesAnySupplier() {
        TavernSimulator tavern = TavernSimulator.getInstance();
        tavern.open(new TavernConfig.Builder().food(100).startGuests(0).build());

        tavern.setSupplier(new BreweryAdapter(new DwarvenBrewery()));
        tavern.restock();

        assertEquals(175, tavern.getFoodAmount());
    }

}
