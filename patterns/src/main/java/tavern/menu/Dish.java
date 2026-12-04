package tavern.menu;

import tavern.visitor.MenuVisitor;

/** [Composite: Leaf] [Decorator: ConcreteComponent] [Visitor: ConcreteElement] простое блюдо. */
public class Dish implements MenuItem {
    private final String name;
    private final int price;
    private final int foodUnits;

    public Dish(String name, int price, int foodUnits) {
        this.name = name;
        this.price = price;
        this.foodUnits = foodUnits;
    }

    @Override
    public String getName() { return name; }

    @Override
    public int getPrice() { return price; }

    @Override
    public int getFoodUnits() { return foodUnits; }

    @Override
    public void accept(MenuVisitor visitor) { visitor.visitDish(this); }
}
