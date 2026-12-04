package tavern.menu.decorators;

import tavern.menu.MenuItem;

/** [Decorator: ConcreteDecorator] острые специи: плюс 3 золота. */
public class SpicedDecorator extends MenuItemDecorator {
    public SpicedDecorator(MenuItem inner) {
        super(inner);
    }

    @Override
    public String getName() { return inner.getName() + " (со специями)"; }

    @Override
    public int getPrice() { return inner.getPrice() + 3; }
}
