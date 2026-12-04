package tavern.service;

import tavern.menu.MenuItem;

/** [Mediator: ConcreteColleague] кухня готовит заказ. */
public class Kitchen extends ServiceColleague {
    public void cook(MenuItem item) {
        System.out.println("[Mediator] Кухня готовит: " + item.getName() + ", сытность " + item.getFoodUnits());
    }
}
