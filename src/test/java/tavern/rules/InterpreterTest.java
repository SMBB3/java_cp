package tavern.rules;

import org.junit.jupiter.api.Test;

import tavern.guests.Guest;
import tavern.races.RaceFactory;

import static org.junit.jupiter.api.Assertions.*;

class InterpreterTest {

    private Guest guest(String race, int hunger, int gold) {
        return new Guest("Тест", RaceFactory.getRace(race, 100, 18, 60), hunger, gold, 30);
    }

    @Test
    void terminalExpressionsWork() {
        Guest guest = guest("ТестГном", 80, 10);

        assertTrue(new RaceIsExpression("ТестГном").interpret(guest));
        assertFalse(new RaceIsExpression("ТестЭльф").interpret(guest));
        assertTrue(new HungerAboveExpression(70).interpret(guest));
        assertFalse(new HungerAboveExpression(90).interpret(guest));
        assertTrue(new GoldBelowExpression(20).interpret(guest));
        assertFalse(new GoldBelowExpression(5).interpret(guest));
    }

    @Test
    void andNeedsBoth() {
        GuestExpression rule = new AndExpression(new HungerAboveExpression(60), new GoldBelowExpression(30));

        assertTrue(rule.interpret(guest("ТестГном", 80, 10)));
        assertFalse(rule.interpret(guest("ТестГном", 80, 50)));
        assertFalse(rule.interpret(guest("ТестГном", 20, 10)));
    }

    @Test
    void orNeedsOne() {
        GuestExpression rule = new OrExpression(new RaceIsExpression("ТестГном"), new GoldBelowExpression(30));

        assertTrue(rule.interpret(guest("ТестГном", 10, 90)));
        assertTrue(rule.interpret(guest("ТестЭльф", 10, 5)));
        assertFalse(rule.interpret(guest("ТестЭльф", 10, 90)));
    }

}
