package tavern.door;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Chain of Responsibility: Handler] проверка на входе, которая может передать гостя следующей проверке. */
public abstract class DoorCheck {
    private DoorCheck next;

    public DoorCheck linkWith(DoorCheck next) {
        this.next = next;
        return next;
    }

    public abstract boolean check(Guest guest, TavernSimulator tavern);

    protected boolean checkNext(Guest guest, TavernSimulator tavern) {
        if (next == null) {
            return true;
        }
        return next.check(guest, tavern);
    }
}
