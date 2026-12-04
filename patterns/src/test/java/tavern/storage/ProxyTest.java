package tavern.storage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {

    @Test
    void staffCanTakeAndAdd() {
        RealStorage real = new RealStorage(100);
        Storage staff = new StorageProxy(real, "STAFF");

        assertEquals(30, staff.take(30));
        assertEquals(70, real.getAmount());

        staff.add(10);
        assertEquals(80, real.getAmount());
    }

    @Test
    void guestIsDenied() {
        RealStorage real = new RealStorage(100);
        Storage guest = new StorageProxy(real, "GUEST");

        assertEquals(0, guest.take(30));
        guest.add(50);

        assertEquals(100, real.getAmount());
    }

    @Test
    void everyoneCanLookAtAmount() {
        RealStorage real = new RealStorage(42);

        assertEquals(42, new StorageProxy(real, "GUEST").getAmount());
    }

    @Test
    void realStorageCannotGiveMoreThanItHas() {
        RealStorage real = new RealStorage(10);

        assertEquals(10, real.take(50));
        assertEquals(0, real.getAmount());
    }

}
