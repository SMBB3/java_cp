package tavern.rules;

import tavern.guests.Guest;

/** [Interpreter: TerminalExpression] раса гостя совпадает с заданной. */
public class RaceIsExpression implements GuestExpression {
    private final String title;

    public RaceIsExpression(String title) {
        this.title = title;
    }

    @Override
    public boolean interpret(Guest guest) {
        return guest.getRace().getTitle().equals(title);
    }
}
