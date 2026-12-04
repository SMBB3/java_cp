package tavern.guests;

import tavern.guests.state.GuestState;
import tavern.guests.state.WaitingState;
import tavern.races.RaceType;

/**
 * Посетитель таверны.
 * [State: Context] поведение зависит от текущего состояния гостя.
 * [Memento: Originator] умеет сохранять и восстанавливать голод, золото и состояние.
 * [Flyweight: Client] хранит ссылку на общий RaceType.
 */
public class Guest {
    private final String name;
    private final RaceType race;
    private final int age;
    private int hunger;
    private int gold;
    private GuestState state = new WaitingState();

    public Guest(String name, RaceType race, int hunger, int gold, int age) {
        this.name = name;
        this.race = race;
        this.hunger = hunger;
        this.gold = gold;
        this.age = age;
    }

    public String getName() { return name; }

    public RaceType getRace() { return race; }

    public int getAge() { return age; }

    public int getHunger() { return hunger; }

    public void setHunger(int hunger) { this.hunger = hunger; }

    public int getGold() { return gold; }

    public void setGold(int gold) { this.gold = gold; }

    public int getMaxHunger() { return race.getMaxHunger(); }

    public void pay(int amount) { this.gold = this.gold - amount; }

    // ---- State ----
    public boolean canBeFed() { return state.canBeFed(); }

    public void sitDown() { state.sitDown(this); }

    public void wakeUp() { state.wakeUp(this); }

    public void leave() { state.leave(this); }

    public void setState(GuestState state) { this.state = state; }

    public String getStateName() { return state.getName(); }

    // ---- Memento ----
    public Memento save() { return new Memento(hunger, gold, state); }

    public void restore(Memento memento) {
        this.hunger = memento.hunger;
        this.gold = memento.gold;
        this.state = memento.state;
    }

    /** [Memento: Memento] снимок состояния гостя. */
    public static class Memento {
        private final int hunger;
        private final int gold;
        private final GuestState state;

        private Memento(int hunger, int gold, GuestState state) {
            this.hunger = hunger;
            this.gold = gold;
            this.state = state;
        }
    }

    @Override
    public String toString() {
        return name + " (" + race + ", голод " + hunger + " из " + getMaxHunger()
                + ", золото " + gold + ", возраст " + age + ", " + state.getName() + ")";
    }
}
