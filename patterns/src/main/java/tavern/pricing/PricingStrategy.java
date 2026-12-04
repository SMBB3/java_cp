package tavern.pricing;

import tavern.guests.Guest;

/** [Strategy: Strategy] способ расчёта цены тарелки для гостя. */
public interface PricingStrategy {
    int priceFor(Guest guest, int basePrice);

    String getName();
}
