package tavern.supply;

/** Обычная ферма, которая сразу привозит еду в нужных единицах. */
public class FarmSupplier implements FoodSupplier {
    private final int amount;

    public FarmSupplier(int amount) {
        this.amount = amount;
    }

    @Override
    public int supply() { return amount; }

    @Override
    public String getName() { return "ферма"; }
}
