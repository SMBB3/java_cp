package tavern.commands;

/** [Command: Command] */
public interface Command {
    void execute();

    void undo();
}
