package tavern.guests.state;

import tavern.guests.Guest;

/** [State: ConcreteState] гость ждёт своей очереди и может сесть за стол. */
public class WaitingState implements GuestState {
    @Override
    public boolean canBeFed() { return true; }

    @Override
    public void sitDown(Guest guest) {
        System.out.println("[State] " + guest.getName() + ": ОЖИДАЕТ -> ЗА СТОЛОМ");
        guest.setState(new SittingState());
    }

    @Override
    public void wakeUp(Guest guest) {
    }

    @Override
    public void leave(Guest guest) {
        System.out.println("[State] " + guest.getName() + ": ОЖИДАЕТ -> УШЁЛ");
        guest.setState(new GoneState());
    }

    @Override
    public String getName() { return "ОЖИДАЕТ"; }
}
