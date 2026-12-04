package tavern.guests;

import tavern.races.RaceFactory;

import java.util.Random;

/** [Factory Method: ConcreteCreator] */
public class OrcGuestCreator extends GuestCreator {
    private static final String[] NAMES = {"Uluk Hoi", "Go Kun", "Ubu Udu"};

    public OrcGuestCreator(Random random) {
        super(random);
    }

    @Override
    protected Guest createGuest() {
        return buildGuest(RaceFactory.getRace("Орк", 200, 15, 80), NAMES);
    }
}
