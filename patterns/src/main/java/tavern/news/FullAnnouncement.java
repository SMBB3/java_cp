package tavern.news;

/** [Bridge: RefinedAbstraction] торжественное объявление. */
public class FullAnnouncement extends Announcement {
    public FullAnnouncement(NoticeChannel channel) {
        super(channel);
    }

    @Override
    public void announce(String event) {
        channel.publish("Слушайте все! " + event + " Заходите ещё!");
    }
}
