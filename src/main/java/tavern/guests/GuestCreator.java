package tavern.guests;

import tavern.races.RaceType;

import java.util.Random;

/** [Factory Method: Creator] */
public abstract class GuestCreator {
    protected final Random random;

    protected GuestCreator(Random random) {
        this.random = random;
    }

    protected abstract Guest createGuest();

    public Guest spawn() {
        Guest guest = createGuest();
        System.out.println("[Factory Method] В таверну пришёл гость: " + guest);
        return guest;
    }

    protected Guest buildGuest(RaceType race, String[] names) {
        String name = names[random.nextInt(names.length)];
        int age = race.getMinAge() + random.nextInt(race.getMaxAge() - race.getMinAge());
        int minHunger = race.getMaxHunger() / 10;
        int hunger = minHunger + random.nextInt(race.getMaxHunger() - minHunger);
        int gold = 10 + random.nextInt(90);
        return new Guest(name, race, hunger, gold, age);
    }
}
