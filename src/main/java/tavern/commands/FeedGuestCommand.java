package tavern.commands;

import tavern.core.TavernSimulator;
import tavern.guests.Guest;

/** [Command: ConcreteCommand] накормить гостя; получатель команды: таверна. Отмена через Memento. */
public class FeedGuestCommand implements Command {
    private final TavernSimulator tavern;
    private final Guest guest;
    private TavernSimulator.Memento saved;

    public FeedGuestCommand(TavernSimulator tavern, Guest guest) {
        this.tavern = tavern;
        this.guest = guest;
    }

    @Override
    public void execute() {
        System.out.println("[Command] Выполняем команду: накормить гостя " + guest.getName());
        saved = tavern.save();
        tavern.feedGuest(guest);
    }

    @Override
    public void undo() {
        System.out.println("[Command] Отменяем команду: накормить гостя " + guest.getName());
        if (saved != null) {
            tavern.restore(saved);
        }
    }
}
