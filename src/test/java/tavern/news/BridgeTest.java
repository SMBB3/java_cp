package tavern.news;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BridgeTest {

    @Test
    void sameAnnouncementWorksWithAnyChannel() {
        List<String> published = new ArrayList<>();
        NoticeChannel recorder = text -> published.add(text);

        new ShortAnnouncement(recorder).announce("Событие");
        new FullAnnouncement(recorder).announce("Событие");

        assertEquals(2, published.size());
        assertEquals("Событие", published.get(0));
        assertTrue(published.get(1).contains("Событие"));
        assertTrue(published.get(1).length() > published.get(0).length());
    }

}
