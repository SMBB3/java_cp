package tavern.door;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Chain of Responsibility: ConcreteHandler] на складе должна быть еда. */
public class FoodInStockCheck extends DoorCheck {
    @Override
    public boolean check(Guest guest, TavernSimulator tavern) {
        if (tavern.getFoodAmount() <= 0) {
            System.out.println("[Chain of Responsibility] Проверка склада: ОТКАЗ, еда закончилась");
            return false;
        }
        System.out.println("[Chain of Responsibility] Проверка склада: пройдена, еды " + tavern.getFoodAmount());
        return checkNext(guest, tavern);
    }
}
