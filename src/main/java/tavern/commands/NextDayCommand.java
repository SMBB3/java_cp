package tavern.commands;

import tavern.core.TavernSimulator;
import tavern.routine.DayRoutine;

/** [Command: ConcreteCommand] запустить следующий день по выбранному распорядку. Отмена через Memento. */
public class NextDayCommand implements Command {
    private final TavernSimulator tavern;
    private final DayRoutine routine;
    private TavernSimulator.Memento saved;

    public NextDayCommand(TavernSimulator tavern, DayRoutine routine) {
        this.tavern = tavern;
        this.routine = routine;
    }

    @Override
    public void execute() {
        System.out.println("[Command] Выполняем команду: следующий день");
        saved = tavern.save();
        tavern.runNextDay(routine);
    }

    @Override
    public void undo() {
        System.out.println("[Command] Отменяем команду: следующий день");
        if (saved != null) {
            tavern.restore(saved);
        }
    }
}
