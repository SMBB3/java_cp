package tavern.menu;

import tavern.visitor.MenuVisitor;

/** [Composite: Component] [Decorator: Component] [Visitor: Element] общий интерфейс блюда, набора и обёрнутого блюда. */
public interface MenuItem {
    String getName();

    int getPrice();

    int getFoodUnits();

    void accept(MenuVisitor visitor);
}
