package tavern.observer;

import tavern.news.Announcement;

/** [Observer: ConcreteObserver] глашатай сообщает о событиях гостям через мост Announcement. */
public class AnnouncerObserver implements TavernObserver {
    private final Announcement announcement;

    public AnnouncerObserver(Announcement announcement) {
        this.announcement = announcement;
    }

    @Override
    public void update(String event) {
        announcement.announce(event);
    }
}
