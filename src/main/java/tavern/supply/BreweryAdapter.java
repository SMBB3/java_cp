package tavern.supply;

/** [Adapter: Adapter] переводит бочки пивоварни в единицы еды (одна бочка: 25 единиц). */
public class BreweryAdapter implements FoodSupplier {
    private static final int FOOD_PER_BARREL = 25;
    private final DwarvenBrewery brewery;

    public BreweryAdapter(DwarvenBrewery brewery) {
        this.brewery = brewery;
    }

    @Override
    public int supply() {
        return brewery.rollOutBarrels() * FOOD_PER_BARREL;
    }

    @Override
    public String getName() { return "гномья пивоварня"; }
}
