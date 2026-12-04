package tavern.hall;

import java.util.ArrayList;
import java.util.List;

/**
 * [Abstract Factory: AbstractProductA] стол.
 * [Prototype: Prototype] умеет создавать свою копию методом clone с глубоким копированием мест.
 */
public abstract class Table implements Cloneable {
    private String name;
    private List<Seat> seats = new ArrayList<>();

    protected Table(String name, int seatCount) {
        this.name = name;
        for (int i = 1; i <= seatCount; i++) {
            seats.add(new Seat(i));
        }
    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<Seat> getSeats() { return seats; }

    public abstract String getMaterial();

    @Override
    public Table clone() {
        try {
            Table copy = (Table) super.clone();
            copy.seats = new ArrayList<>();
            for (Seat seat : this.seats) {
                copy.seats.add(new Seat(seat.getNumber()));
            }
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return name + " (" + getMaterial() + ", мест: " + seats.size() + ")";
    }
}
