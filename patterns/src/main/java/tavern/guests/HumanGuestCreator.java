package tavern.guests;

import tavern.races.RaceFactory;

import java.util.Random;

/** [Factory Method: ConcreteCreator] */
public class HumanGuestCreator extends GuestCreator {
    private static final String[] NAMES = {"Isolda", "Boris", "Artem", "Ignat"};

    public HumanGuestCreator(Random random) {
        super(random);
    }

    @Override
    protected Guest createGuest() {
        return buildGuest(RaceFactory.getRace("Человек", 100, 18, 60), NAMES);
    }
}
