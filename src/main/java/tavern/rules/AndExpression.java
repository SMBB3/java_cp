package tavern.rules;

import tavern.guests.Guest;

/** [Interpreter: NonterminalExpression] истинно, если истинны оба выражения. */
public class AndExpression implements GuestExpression {
    private final GuestExpression left;
    private final GuestExpression right;

    public AndExpression(GuestExpression left, GuestExpression right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean interpret(Guest guest) {
        return left.interpret(guest) && right.interpret(guest);
    }
}
