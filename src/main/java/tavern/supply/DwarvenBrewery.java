package tavern.supply;

/** [Adapter: Adaptee] гномья пивоварня привозит бочки, а не единицы еды. */
public class DwarvenBrewery {
    public int rollOutBarrels() {
        System.out.println("[Adapter] Гномья пивоварня выкатила 3 бочки");
        return 3;
    }
}
