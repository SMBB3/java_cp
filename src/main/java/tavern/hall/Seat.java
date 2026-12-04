package tavern.hall;

/** Место за столом (изменяемый объект, из-за него важно глубокое копирование стола). */
public class Seat {
    private int number;

    public Seat(int number) {
        this.number = number;
    }

    public int getNumber() { return number; }

    public void setNumber(int number) { this.number = number; }
}
