package tavern.guests.state;

import tavern.guests.Guest;

/** [State: ConcreteState] гость уже сидит за столом, второй раз его кормить нельзя. */
public class SittingState implements GuestState {
    @Override
    public boolean canBeFed() { return false; }

    @Override
    public void sitDown(Guest guest) {
        System.out.println("[State] " + guest.getName() + " уже сидит за столом");
    }

    @Override
    public void wakeUp(Guest guest) {
        System.out.println("[State] " + guest.getName() + ": ЗА СТОЛОМ -> ОЖИДАЕТ (новый день)");
        guest.setState(new WaitingState());
    }

    @Override
    public void leave(Guest guest) {
        System.out.println("[State] " + guest.getName() + ": ЗА СТОЛОМ -> УШЁЛ");
        guest.setState(new GoneState());
    }

    @Override
    public String getName() { return "ЗА СТОЛОМ"; }
}
