package tavern.rules;

import tavern.guests.Guest;

/** [Interpreter: TerminalExpression] золота у гостя меньше порога. */
public class GoldBelowExpression implements GuestExpression {
    private final int limit;

    public GoldBelowExpression(int limit) {
        this.limit = limit;
    }

    @Override
    public boolean interpret(Guest guest) {
        return guest.getGold() < limit;
    }
}
