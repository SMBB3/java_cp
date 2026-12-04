package tavern.hall;

/** [Abstract Factory: ConcreteProductA] [Prototype: ConcretePrototype] */
public class WoodenTable extends Table {
    public WoodenTable(String name) {
        super(name, 4);
    }

    @Override
    public String getMaterial() { return "дерево"; }
}
