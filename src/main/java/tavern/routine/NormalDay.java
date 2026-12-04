package tavern.routine;

import tavern.core.TavernSimulator;

/** [Template Method: ConcreteClass] обычный день: приходит один новый гость. */
public class NormalDay extends DayRoutine {
    @Override
    protected String getTitle() { return "обычный день"; }

    @Override
    protected void welcomeNewGuests(TavernSimulator tavern) {
        System.out.println("[Template Method] Шаг 3: в таверну заходит один гость");
        tavern.spawnGuest();
    }
}
