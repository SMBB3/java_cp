package tavern.races;

/**
 * [Flyweight: Flyweight] общие данные расы: название, предел голода, диапазон возраста.
 * Имя, голод и золото конкретного гостя хранятся в самом госте (внешнее состояние).
 */
public class RaceType {
    private final String title;
    private final int maxHunger;
    private final int minAge;
    private final int maxAge;

    RaceType(String title, int maxHunger, int minAge, int maxAge) {
        this.title = title;
        this.maxHunger = maxHunger;
        this.minAge = minAge;
        this.maxAge = maxAge;
    }

    public String getTitle() { return title; }

    public int getMaxHunger() { return maxHunger; }

    public int getMinAge() { return minAge; }

    public int getMaxAge() { return maxAge; }

    @Override
    public String toString() { return title; }
}
