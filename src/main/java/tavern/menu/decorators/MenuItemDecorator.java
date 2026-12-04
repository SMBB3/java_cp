package tavern.menu.decorators;

import tavern.menu.MenuItem;
import tavern.visitor.MenuVisitor;

/** [Decorator: Decorator] хранит обёрнутое блюдо и по умолчанию передаёт ему вызовы. */
public abstract class MenuItemDecorator implements MenuItem {
    protected final MenuItem inner;

    protected MenuItemDecorator(MenuItem inner) {
        this.inner = inner;
    }

    @Override
    public String getName() { return inner.getName(); }

    @Override
    public int getPrice() { return inner.getPrice(); }

    @Override
    public int getFoodUnits() { return inner.getFoodUnits(); }

    @Override
    public void accept(MenuVisitor visitor) { visitor.visitExtra(this); }
}
