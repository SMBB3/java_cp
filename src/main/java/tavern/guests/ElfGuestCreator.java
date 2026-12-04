package tavern.guests;

import tavern.races.RaceFactory;

import java.util.Random;

/** [Factory Method: ConcreteCreator] */
public class ElfGuestCreator extends GuestCreator {
    private static final String[] NAMES = {"Duadrial", "LadaNivia", "Zelda"};

    public ElfGuestCreator(Random random) {
        super(random);
    }

    @Override
    protected Guest createGuest() {
        return buildGuest(RaceFactory.getRace("Эльф", 70, 100, 800), NAMES);
    }
}
