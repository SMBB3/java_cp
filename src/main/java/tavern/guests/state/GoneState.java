package tavern.guests.state;

import tavern.guests.Guest;

/** [State: ConcreteState] гость покинул таверну. */
public class GoneState implements GuestState {
    @Override
    public boolean canBeFed() { return false; }

    @Override
    public void sitDown(Guest guest) {
        System.out.println("[State] " + guest.getName() + " уже ушёл, сесть не может");
    }

    @Override
    public void wakeUp(Guest guest) {
    }

    @Override
    public void leave(Guest guest) {
    }

    @Override
    public String getName() { return "УШЁЛ"; }
}
