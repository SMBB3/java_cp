package tavern.hall;

/** [Abstract Factory: AbstractProductB] тарелка: сколько еды в ней помещается и сколько она стоит. */
public interface Plate {
    int getSize();

    int getCost();

    String getName();
}
