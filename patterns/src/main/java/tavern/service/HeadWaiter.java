package tavern.service;

import tavern.guests.Guest;
import tavern.menu.MenuItem;

/** [Mediator: ConcreteMediator] знает, как связаны официант, кухня и кассир. */
public class HeadWaiter implements ServiceMediator {
    private Waiter waiter;
    private Kitchen kitchen;
    private Cashier cashier;

    public void register(Waiter waiter, Kitchen kitchen, Cashier cashier) {
        this.waiter = waiter;
        this.kitchen = kitchen;
        this.cashier = cashier;
        waiter.setMediator(this);
        kitchen.setMediator(this);
        cashier.setMediator(this);
    }

    @Override
    public void onEvent(ServiceColleague sender, String event, Guest guest, MenuItem item) {
        if (sender == waiter && event.equals("ORDER")) {
            System.out.println("[Mediator] Старший официант решает, что делать с заказом");
            if (cashier.canPay(guest, item)) {
                kitchen.cook(item);
                cashier.charge(guest, item);
                waiter.deliver(guest, item);
            } else {
                waiter.refuse(guest, item);
            }
        }
    }
}
