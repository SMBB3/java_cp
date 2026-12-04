package tavern.hall;

/** [Abstract Factory: ConcreteProductB] */
public class SilverPlate implements Plate {
    @Override
    public int getSize() { return 40; }

    @Override
    public int getCost() { return 25; }

    @Override
    public String getName() { return "серебряная тарелка"; }
}
