package tavern.door;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Chain of Responsibility: ConcreteHandler] у гостя должно хватать золота на тарелку. */
public class GoldCheck extends DoorCheck {
    @Override
    public boolean check(Guest guest, TavernSimulator tavern) {
        int price = tavern.getPlateCostFor(guest);
        if (guest.getGold() < price) {
            System.out.println("[Chain of Responsibility] Проверка золота: ОТКАЗ, нужно " + price
                    + ", у гостя " + guest.getGold());
            return false;
        }
        System.out.println("[Chain of Responsibility] Проверка золота: пройдена, цена " + price);
        return checkNext(guest, tavern);
    }
}
