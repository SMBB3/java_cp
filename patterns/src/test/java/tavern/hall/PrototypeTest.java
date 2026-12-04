package tavern.hall;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrototypeTest {

    @Test
    void cloneIsNotSameObjectButSameClass() {
        Table original = new WoodenTable("Стол");
        Table copy = original.clone();

        assertNotSame(original, copy);
        assertEquals(original.getClass(), copy.getClass());
    }

    @Test
    void cloneHasOwnSeats() {
        Table original = new WoodenTable("Стол");
        Table copy = original.clone();

        assertNotSame(original.getSeats(), copy.getSeats());
        assertNotSame(original.getSeats().get(0), copy.getSeats().get(0));
        assertEquals(original.getSeats().size(), copy.getSeats().size());
    }

    @Test
    void changingCopyDoesNotChangeOriginal() {
        Table original = new OakTable("Стол");
        Table copy = original.clone();

        copy.getSeats().get(0).setNumber(99);
        copy.setName("Другой стол");

        assertEquals(1, original.getSeats().get(0).getNumber());
        assertEquals("Стол", original.getName());
    }

}
