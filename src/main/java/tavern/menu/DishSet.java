package tavern.menu;

import tavern.visitor.MenuVisitor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** [Composite: Composite] [Visitor: ConcreteElement] комплексный обед со скидкой 10 процентов. */
public class DishSet implements MenuItem {
    private final String name;
    private final List<MenuItem> items = new ArrayList<>();

    public DishSet(String name) {
        this.name = name;
    }

    public void addItem(MenuItem item) { items.add(item); }

    public List<MenuItem> getItems() { return Collections.unmodifiableList(items); }

    @Override
    public String getName() { return name; }

    @Override
    public int getPrice() {
        int sum = 0;
        for (MenuItem item : items) {
            sum = sum + item.getPrice();
        }
        return sum * 9 / 10;
    }

    @Override
    public int getFoodUnits() {
        int sum = 0;
        for (MenuItem item : items) {
            sum = sum + item.getFoodUnits();
        }
        return sum;
    }

    @Override
    public void accept(MenuVisitor visitor) { visitor.visitSet(this); }
}
