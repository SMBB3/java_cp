package tavern.door;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Chain of Responsibility: ConcreteHandler] гость не должен уже сидеть за столом. */
public class NotSittingCheck extends DoorCheck {
    @Override
    public boolean check(Guest guest, TavernSimulator tavern) {
        if (!guest.canBeFed()) {
            System.out.println("[Chain of Responsibility] Проверка состояния: ОТКАЗ, " + guest.getName()
                    + " сейчас " + guest.getStateName());
            return false;
        }
        System.out.println("[Chain of Responsibility] Проверка состояния: пройдена");
        return checkNext(guest, tavern);
    }
}
