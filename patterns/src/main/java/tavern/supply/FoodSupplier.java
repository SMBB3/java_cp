package tavern.supply;

/** [Adapter: Target] поставщик еды в понятных таверне единицах. */
public interface FoodSupplier {
    int supply();

    String getName();
}
