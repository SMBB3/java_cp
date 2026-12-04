package tavern.commands;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Command: ConcreteCommand] выгнать гостя. Отмена через Memento. */
public class ExpelGuestCommand implements Command {
    private final TavernSimulator tavern;
    private final Guest guest;
    private TavernSimulator.Memento saved;

    public ExpelGuestCommand(TavernSimulator tavern, Guest guest) {
        this.tavern = tavern;
        this.guest = guest;
    }

    @Override
    public void execute() {
        System.out.println("[Command] Выполняем команду: выгнать гостя " + guest.getName());
        saved = tavern.save();
        tavern.expelGuest(guest);
    }

    @Override
    public void undo() {
        System.out.println("[Command] Отменяем команду: выгнать гостя " + guest.getName());
        if (saved != null) {
            tavern.restore(saved);
        }
    }
}
