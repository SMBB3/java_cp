package tavern.visitor;

import tavern.menu.Dish;
import tavern.menu.DishSet;
import tavern.menu.decorators.MenuItemDecorator;

/** [Visitor: Visitor] */
public interface MenuVisitor {
    void visitDish(Dish dish);

    void visitSet(DishSet set);

    void visitExtra(MenuItemDecorator decorated);
}
