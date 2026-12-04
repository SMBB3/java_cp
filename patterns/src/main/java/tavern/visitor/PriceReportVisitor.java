package tavern.visitor;

import tavern.menu.Dish;
import tavern.menu.DishSet;
import tavern.menu.MenuItem;
import tavern.menu.decorators.MenuItemDecorator;

/** [Visitor: ConcreteVisitor] считает цену отдельных позиций, сытность и количество блюд, не меняя классы меню. */
public class PriceReportVisitor implements MenuVisitor {
    private int totalPrice = 0;
    private int totalFoodUnits = 0;
    private int dishCount = 0;
    private int setCount = 0;

    @Override
    public void visitDish(Dish dish) {
        dishCount++;
        totalPrice = totalPrice + dish.getPrice();
        totalFoodUnits = totalFoodUnits + dish.getFoodUnits();
    }

    @Override
    public void visitSet(DishSet set) {
        setCount++;
        for (MenuItem item : set.getItems()) {
            item.accept(this);
        }
    }

    @Override
    public void visitExtra(MenuItemDecorator decorated) {
        dishCount++;
        totalPrice = totalPrice + decorated.getPrice();
        totalFoodUnits = totalFoodUnits + decorated.getFoodUnits();
    }

    public int getTotalPrice() { return totalPrice; }

    public int getTotalFoodUnits() { return totalFoodUnits; }

    public int getDishCount() { return dishCount; }

    public int getSetCount() { return setCount; }
}
