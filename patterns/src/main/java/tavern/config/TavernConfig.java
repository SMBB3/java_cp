package tavern.config;

import tavern.hall.CommonHallFactory;
import tavern.hall.HallFactory;

/**
 * Начальные настройки таверны.
 * [Builder: Product] собирается строителем TavernConfig.Builder.
 */
public class TavernConfig {
    private final int startGold;
    private final int startFood;
    private final int tableCount;
    private final int foodGrow;
    private final int startGuests;
    private final long seed;
    private final HallFactory hall;

    private TavernConfig(Builder builder) {
        this.startGold = builder.startGold;
        this.startFood = builder.startFood;
        this.tableCount = builder.tableCount;
        this.foodGrow = builder.foodGrow;
        this.startGuests = builder.startGuests;
        this.seed = builder.seed;
        this.hall = builder.hall;
    }

    /** [Builder: Builder / ConcreteBuilder] */
    public static class Builder {
        private int startGold = 50;
        private int startFood = 100;
        private int tableCount = 3;
        private int foodGrow = 80;
        private int startGuests = 4;
        private long seed = 42;
        private HallFactory hall = new CommonHallFactory();

        public Builder gold(int startGold) {
            this.startGold = startGold;
            return this;
        }

        public Builder food(int startFood) {
            this.startFood = startFood;
            return this;
        }

        public Builder tables(int tableCount) {
            this.tableCount = tableCount;
            return this;
        }

        public Builder foodGrow(int foodGrow) {
            this.foodGrow = foodGrow;
            return this;
        }

        public Builder startGuests(int startGuests) {
            this.startGuests = startGuests;
            return this;
        }

        public Builder seed(long seed) {
            this.seed = seed;
            return this;
        }

        public Builder hall(HallFactory hall) {
            this.hall = hall;
            return this;
        }

        public TavernConfig build() {
            if (tableCount <= 0) {
                throw new IllegalStateException("В таверне должен быть хотя бы один стол");
            }
            System.out.println("[Builder] Настройки собраны: золото " + startGold + ", еда " + startFood
                    + ", столов " + tableCount + ", зал: " + hall.getHallName());
            return new TavernConfig(this);
        }
    }

    public int getStartGold() { return startGold; }

    public int getStartFood() { return startFood; }

    public int getTableCount() { return tableCount; }

    public int getFoodGrow() { return foodGrow; }

    public int getStartGuests() { return startGuests; }

    public long getSeed() { return seed; }

    public HallFactory getHall() { return hall; }
}
