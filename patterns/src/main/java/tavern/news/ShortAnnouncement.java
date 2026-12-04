package tavern.news;

/** [Bridge: RefinedAbstraction] короткое объявление. */
public class ShortAnnouncement extends Announcement {
    public ShortAnnouncement(NoticeChannel channel) {
        super(channel);
    }

    @Override
    public void announce(String event) {
        channel.publish(event);
    }
}
