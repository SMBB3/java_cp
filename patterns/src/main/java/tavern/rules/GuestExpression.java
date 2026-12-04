package tavern.rules;

import tavern.guests.Guest;

/** [Interpreter: AbstractExpression] */
public interface GuestExpression {
    boolean interpret(Guest guest);
}
