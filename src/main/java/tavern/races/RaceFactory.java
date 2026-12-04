package tavern.races;

import java.util.HashMap;
import java.util.Map;

/** [Flyweight: FlyweightFactory] создаёт тип расы один раз и выдаёт его повторно. */
public class RaceFactory {
    private static final Map<String, RaceType> CACHE = new HashMap<>();

    private RaceFactory() {
    }

    public static RaceType getRace(String title, int maxHunger, int minAge, int maxAge) {
        RaceType race = CACHE.get(title);
        if (race == null) {
            race = new RaceType(title, maxHunger, minAge, maxAge);
            CACHE.put(title, race);
            System.out.println("[Flyweight] Создан новый тип расы в памяти: " + title);
        }
        return race;
    }

    public static int getCreatedCount() {
        return CACHE.size();
    }
}
