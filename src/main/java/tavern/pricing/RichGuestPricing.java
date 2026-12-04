package tavern.pricing;

import tavern.guests.Guest;

/** [Strategy: ConcreteStrategy] богатые гости (больше 70 золота) платят вдвое больше. */
public class RichGuestPricing implements PricingStrategy {
    @Override
    public int priceFor(Guest guest, int basePrice) {
        if (guest.getGold() > 70) {
            return basePrice * 2;
        }
        return basePrice;
    }

    @Override
    public String getName() { return "цена для богатых"; }
}
