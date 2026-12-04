package tavern.queue;

import tavern.guests.Guest;

import java.util.List;

/** [Iterator: Aggregate] очередь гостей, которая выдаёт разные итераторы. */
public class GuestQueue {
    private final List<Guest> guests;

    public GuestQueue(List<Guest> guests) {
        this.guests = guests;
    }

    public GuestIterator<Guest> iterator() {
        return new QueueIterator<>(guests);
    }

    public GuestIterator<Guest> hungryIterator(int percent) {
        return new HungryGuestIterator(guests, percent);
    }
}
