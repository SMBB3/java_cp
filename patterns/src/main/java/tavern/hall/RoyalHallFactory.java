package tavern.hall;

/** [Abstract Factory: ConcreteFactory] королевский зал. */
public class RoyalHallFactory implements HallFactory {
    @Override
    public Table createTable(String name) { return new OakTable(name); }

    @Override
    public Plate createPlate() { return new SilverPlate(); }

    @Override
    public String getHallName() { return "королевский зал"; }
}
