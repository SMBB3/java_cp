package tavern.queue;

import tavern.guests.Guest;

import java.util.List;

/** [Iterator: ConcreteIterator] пропускает сытых и выдаёт только тех, у кого голод выше заданного процента. */
public class HungryGuestIterator implements GuestIterator<Guest> {
    private final List<Guest> guests;
    private final int percent;
    private int position = 0;

    public HungryGuestIterator(List<Guest> guests, int percent) {
        this.guests = guests;
        this.percent = percent;
        skipToHungry();
    }

    private boolean isHungry(Guest guest) {
        return guest.getHunger() * 100 > percent * guest.getMaxHunger();
    }

    private void skipToHungry() {
        while (position < guests.size() && !isHungry(guests.get(position))) {
            position++;
        }
    }

    @Override
    public boolean hasNext() { return position < guests.size(); }

    @Override
    public Guest next() {
        Guest guest = guests.get(position);
        position++;
        skipToHungry();
        return guest;
    }
}
