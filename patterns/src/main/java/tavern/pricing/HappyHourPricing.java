package tavern.pricing;

import tavern.guests.Guest;

/** [Strategy: ConcreteStrategy] счастливый час: половина цены. */
public class HappyHourPricing implements PricingStrategy {
    @Override
    public int priceFor(Guest guest, int basePrice) { return Math.max(1, basePrice / 2); }

    @Override
    public String getName() { return "счастливый час"; }
}
