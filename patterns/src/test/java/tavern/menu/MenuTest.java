package tavern.menu;

import org.junit.jupiter.api.Test;

import tavern.menu.decorators.ExtraPortionDecorator;
import tavern.menu.decorators.SpicedDecorator;
import tavern.visitor.PriceReportVisitor;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    private final MenuItem porridge = new Dish("Каша", 5, 15);
    private final MenuItem roast = new Dish("Жаркое", 12, 40);
    private final MenuItem ale = new Dish("Эль", 6, 5);

    private DishSet lunch() {
        DishSet set = new DishSet("Обед");
        set.addItem(porridge);
        set.addItem(roast);
        set.addItem(ale);
        return set;
    }

    @Test
    void setSumsPriceWithDiscountAndFoodUnits() {
        DishSet lunch = lunch();

        assertEquals(20, lunch.getPrice());
        assertEquals(60, lunch.getFoodUnits());
    }

    @Test
    void extraPortionChangesPriceAndFood() {
        MenuItem big = new ExtraPortionDecorator(roast);

        assertEquals(18, big.getPrice());
        assertEquals(80, big.getFoodUnits());
        assertTrue(big.getName().contains("двойная порция"));
    }

    @Test
    void spicedChangesOnlyPrice() {
        MenuItem spicy = new SpicedDecorator(roast);

        assertEquals(15, spicy.getPrice());
        assertEquals(40, spicy.getFoodUnits());
    }

    @Test
    void decoratorsCanBeStacked() {
        MenuItem item = new SpicedDecorator(new ExtraPortionDecorator(roast));

        assertEquals(21, item.getPrice());
        assertEquals(80, item.getFoodUnits());
        assertTrue(item.getName().contains("со специями"));
    }

    @Test
    void visitorCountsNestedItems() {
        DishSet feast = new DishSet("Пир");
        feast.addItem(lunch());
        feast.addItem(new SpicedDecorator(new ExtraPortionDecorator(roast)));

        PriceReportVisitor visitor = new PriceReportVisitor();
        feast.accept(visitor);

        assertEquals(4, visitor.getDishCount());
        assertEquals(2, visitor.getSetCount());
        assertEquals(44, visitor.getTotalPrice());
        assertEquals(140, visitor.getTotalFoodUnits());
    }

}
