package tavern.menu.decorators;

import tavern.menu.MenuItem;

/** [Decorator: ConcreteDecorator] двойная порция: еды вдвое больше, цена выше на половину. */
public class ExtraPortionDecorator extends MenuItemDecorator {
    public ExtraPortionDecorator(MenuItem inner) {
        super(inner);
    }

    @Override
    public String getName() { return inner.getName() + " (двойная порция)"; }

    @Override
    public int getPrice() { return inner.getPrice() * 3 / 2; }

    @Override
    public int getFoodUnits() { return inner.getFoodUnits() * 2; }
}
