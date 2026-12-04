package tavern.door;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Chain of Responsibility: ConcreteHandler] должен быть свободный стол. */
public class FreeTableCheck extends DoorCheck {
    @Override
    public boolean check(Guest guest, TavernSimulator tavern) {
        if (tavern.getFreeTables() <= 0) {
            System.out.println("[Chain of Responsibility] Проверка столов: ОТКАЗ, свободных столов нет");
            return false;
        }
        System.out.println("[Chain of Responsibility] Проверка столов: пройдена, свободно " + tavern.getFreeTables());
        return checkNext(guest, tavern);
    }
}
