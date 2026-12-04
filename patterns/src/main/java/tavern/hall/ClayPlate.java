package tavern.hall;

/** [Abstract Factory: ConcreteProductB] */
public class ClayPlate implements Plate {
    @Override
    public int getSize() { return 20; }

    @Override
    public int getCost() { return 10; }

    @Override
    public String getName() { return "глиняная тарелка"; }
}
