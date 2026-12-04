package tavern.guests;

import java.util.Random;

/** [Factory Method: Client] выбирает случайного создателя гостей, как генератор посетителей. */
public class GuestSpawner {
    private final Random random;
    private final GuestCreator[] creators;

    public GuestSpawner(Random random) {
        this.random = random;
        this.creators = new GuestCreator[]{
                new HumanGuestCreator(random),
                new ElfGuestCreator(random),
                new DwarfGuestCreator(random),
                new OrcGuestCreator(random)
        };
    }

    public Guest spawnRandom() {
        return creators[random.nextInt(creators.length)].spawn();
    }
}
