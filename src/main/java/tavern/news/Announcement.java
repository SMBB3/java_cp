package tavern.news;

/** [Bridge: Abstraction] что объявить, независимо от способа доставки. */
public abstract class Announcement {
    protected final NoticeChannel channel;

    protected Announcement(NoticeChannel channel) {
        this.channel = channel;
    }

    public abstract void announce(String event);
}
