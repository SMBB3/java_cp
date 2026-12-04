package tavern.hall;

/** [Abstract Factory: AbstractFactory] создаёт семейство: стол и тарелку одного стиля. */
public interface HallFactory {
    Table createTable(String name);

    Plate createPlate();

    String getHallName();
}
