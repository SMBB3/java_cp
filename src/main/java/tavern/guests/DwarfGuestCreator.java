package tavern.guests;

import tavern.races.RaceFactory;

import java.util.Random;

/** [Factory Method: ConcreteCreator] */
public class DwarfGuestCreator extends GuestCreator {
    private static final String[] NAMES = {"Gomly", "Bimbo", "Torin"};

    public DwarfGuestCreator(Random random) {
        super(random);
    }

    @Override
    protected Guest createGuest() {
        return buildGuest(RaceFactory.getRace("Гном", 150, 40, 300), NAMES);
    }
}
