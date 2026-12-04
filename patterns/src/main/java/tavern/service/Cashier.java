package tavern.service;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;
import tavern.menu.MenuItem;

/** [Mediator: ConcreteColleague] кассир берёт плату и кладёт золото в казну таверны. */
public class Cashier extends ServiceColleague {
    private final TavernSimulator tavern;

    public Cashier(TavernSimulator tavern) {
        this.tavern = tavern;
    }

    public boolean canPay(Guest guest, MenuItem item) {
        return guest.getGold() >= item.getPrice();
    }

    public void charge(Guest guest, MenuItem item) {
        guest.pay(item.getPrice());
        tavern.addGold(item.getPrice());
        System.out.println("[Mediator] Кассир взял " + item.getPrice() + " золота, в казне " + tavern.getGold());
    }
}
