package tavern.service;

import tavern.guests.Guest;
import tavern.menu.MenuItem;

/** [Mediator: ConcreteColleague] официант принимает заказ и приносит еду. */
public class Waiter extends ServiceColleague {
    public void takeOrder(Guest guest, MenuItem item) {
        System.out.println("[Mediator] Официант принял заказ: " + guest.getName() + " хочет " + item.getName());
        mediator.onEvent(this, "ORDER", guest, item);
    }

    public void deliver(Guest guest, MenuItem item) {
        guest.setHunger(Math.max(0, guest.getHunger() - item.getFoodUnits()));
        System.out.println("[Mediator] Официант принёс " + item.getName() + ", голод гостя " + guest.getName()
                + " теперь " + guest.getHunger());
    }

    public void refuse(Guest guest, MenuItem item) {
        System.out.println("[Mediator] Официант разводит руками: " + guest.getName() + " не может заплатить "
                + item.getPrice() + " золота");
    }
}
