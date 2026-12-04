package tavern.rules;

import tavern.guests.Guest;

/** [Interpreter: NonterminalExpression] истинно, если истинно хотя бы одно выражение. */
public class OrExpression implements GuestExpression {
    private final GuestExpression left;
    private final GuestExpression right;

    public OrExpression(GuestExpression left, GuestExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Guest guest) {
        return left.interpret(guest) || right.interpret(guest);
    }
}
