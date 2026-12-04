package tavern.guests;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class FactoryMethodTest {

    private void check(GuestCreator creator, String race, int maxHunger, int minAge, int maxAge) {
        for (int i = 0; i < 20; i++) {
            Guest guest = creator.spawn();

            assertEquals(race, guest.getRace().getTitle());
            assertTrue(guest.getHunger() >= maxHunger / 10 && guest.getHunger() < maxHunger);
            assertTrue(guest.getAge() >= minAge && guest.getAge() < maxAge);
            assertTrue(guest.getGold() >= 10 && guest.getGold() < 100);
        }
    }

    @Test
    void humanCreatorMakesHumans() {
        check(new HumanGuestCreator(new Random(1)), "Человек", 100, 18, 60);
    }

    @Test
    void elfCreatorMakesElves() {
        check(new ElfGuestCreator(new Random(1)), "Эльф", 70, 100, 800);
    }

    @Test
    void dwarfCreatorMakesDwarves() {
        check(new DwarfGuestCreator(new Random(1)), "Гном", 150, 40, 300);
    }

    @Test
    void orcCreatorMakesOrcs() {
        check(new OrcGuestCreator(new Random(1)), "Орк", 200, 15, 80);
    }

    @Test
    void spawnerAlwaysReturnsGuest() {
        GuestSpawner spawner = new GuestSpawner(new Random(5));

        assertNotNull(spawner.spawnRandom());
    }

}
