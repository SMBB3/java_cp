package tavern.guests.state;

import tavern.guests.Guest;

/** [State: State] */
public interface GuestState {
    boolean canBeFed();

    void sitDown(Guest guest);

    void wakeUp(Guest guest);

    void leave(Guest guest);

    String getName();
}
