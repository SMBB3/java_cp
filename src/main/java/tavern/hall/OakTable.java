package tavern.hall;

/** [Abstract Factory: ConcreteProductA] [Prototype: ConcretePrototype] */
public class OakTable extends Table {
    public OakTable(String name) {
        super(name, 6);
    }

    @Override
    public String getMaterial() { return "дуб"; }
}
