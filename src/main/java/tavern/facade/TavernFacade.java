package tavern.facade;

import tavern.core.TavernSimulator;
import tavern.door.DoorCheck;
import tavern.guests.Guest;
import tavern.menu.MenuItem;
import tavern.queue.GuestIterator;
import tavern.queue.GuestQueue;
import tavern.service.Waiter;

/** [Facade] скрывает проверки на входе, кормление, заказы и отчёт за простыми методами. */
public class TavernFacade {
    private final TavernSimulator tavern;
    private final DoorCheck doorChain;
    private final Waiter waiter;

    public TavernFacade(TavernSimulator tavern, DoorCheck doorChain, Waiter waiter) {
        this.tavern = tavern;
        this.doorChain = doorChain;
        this.waiter = waiter;
    }

    public boolean serve(Guest guest) {
        System.out.println("[Facade] Обслуживаем гостя " + guest.getName());
        if (!doorChain.check(guest, tavern)) {
            System.out.println("[Facade] Гостя не пустили к столу");
            return false;
        }
        return tavern.feedGuest(guest);
    }

    public void orderFromMenu(Guest guest, MenuItem item) {
        System.out.println("[Facade] Заказ из меню для гостя " + guest.getName());
        waiter.takeOrder(guest, item);
    }

    public void printReport() {
        System.out.println("[Facade] Отчёт: день " + tavern.getDay() + ", золото " + tavern.getGold()
                + ", еды " + tavern.getFoodAmount() + ", свободных столов " + tavern.getFreeTables()
                + " из " + tavern.getAllTables());
        GuestIterator<Guest> iterator = new GuestQueue(tavern.getGuests()).iterator();
        while (iterator.hasNext()) {
            System.out.println("[Facade]   гость: " + iterator.next());
        }
    }
}
