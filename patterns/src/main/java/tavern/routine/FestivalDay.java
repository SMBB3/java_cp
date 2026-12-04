package tavern.routine;

import tavern.core.TavernSimulator;

/** [Template Method: ConcreteClass] праздничный день: двойная поставка еды и три новых гостя. */
public class FestivalDay extends DayRoutine {
    @Override
    protected String getTitle() { return "праздничный день"; }

    @Override
    protected void restock(TavernSimulator tavern) {
        super.restock(tavern);
        System.out.println("[Template Method] Праздничная добавка: вторая поставка");
        tavern.restock();
    }

    @Override
    protected void welcomeNewGuests(TavernSimulator tavern) {
        System.out.println("[Template Method] Шаг 3: на праздник приходят три гостя");
        for (int i = 0; i < 3; i++) {
            tavern.spawnGuest();
        }
    }
}
