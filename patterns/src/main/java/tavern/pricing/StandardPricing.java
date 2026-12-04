package tavern.pricing;

import tavern.guests.Guest;

/** [Strategy: ConcreteStrategy] обычная цена. */
public class StandardPricing implements PricingStrategy {
    @Override
    public int priceFor(Guest guest, int basePrice) { return basePrice; }

    @Override
    public String getName() { return "обычная цена"; }
}
