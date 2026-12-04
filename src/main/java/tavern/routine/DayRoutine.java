package tavern.routine;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Template Method: AbstractClass] порядок шагов дня зафиксирован, отдельные шаги меняют подклассы. */
public abstract class DayRoutine {
    private static final int HUNGER_GROW_MIN = 2;
    private static final int HUNGER_GROW_MAX = 8;

    public final void run(TavernSimulator tavern) {
        tavern.advanceDay();
        System.out.println("[Template Method] День " + tavern.getDay() + ": " + getTitle());
        growHunger(tavern);
        restock(tavern);
        welcomeNewGuests(tavern);
        System.out.println("[Template Method] Итог дня: золото " + tavern.getGold() + ", еды " + tavern.getFoodAmount()
                + ", гостей " + tavern.getGuests().size());
    }

    protected abstract String getTitle();

    protected abstract void welcomeNewGuests(TavernSimulator tavern);

    protected void growHunger(TavernSimulator tavern) {
        System.out.println("[Template Method] Шаг 1: гости просыпаются и снова хотят есть");
        for (Guest guest : tavern.getGuestsCopy()) {
            guest.wakeUp();
            int grow = HUNGER_GROW_MIN + tavern.getRandom().nextInt(HUNGER_GROW_MAX - HUNGER_GROW_MIN);
            guest.setHunger(guest.getHunger() + grow);
            if (guest.getHunger() >= guest.getMaxHunger()) {
                System.out.println("[Template Method] " + guest.getName() + " слишком голоден и уходит");
                tavern.expelGuest(guest);
            }
        }
    }

    protected void restock(TavernSimulator tavern) {
        System.out.println("[Template Method] Шаг 2: поставка еды");
        tavern.restock();
    }
}
