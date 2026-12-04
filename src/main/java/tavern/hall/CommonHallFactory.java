package tavern.hall;

/** [Abstract Factory: ConcreteFactory] простой общий зал. */
public class CommonHallFactory implements HallFactory {
    @Override
    public Table createTable(String name) { return new WoodenTable(name); }

    @Override
    public Plate createPlate() { return new ClayPlate(); }

    @Override
    public String getHallName() { return "общий зал"; }
}
