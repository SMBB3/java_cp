package tavern.rules;

import tavern.guests.Guest;

/** [Interpreter: TerminalExpression] голод выше заданного процента от предела расы. */
public class HungerAboveExpression implements GuestExpression {
    private final int percent;

    public HungerAboveExpression(int percent) {
        this.percent = percent;
    }

    @Override
    public boolean interpret(Guest guest) {
        return guest.getHunger() * 100 > percent * guest.getMaxHunger();
    }
}
