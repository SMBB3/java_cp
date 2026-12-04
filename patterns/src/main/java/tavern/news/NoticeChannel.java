package tavern.news;

/** [Bridge: Implementor] как донести объявление до гостей. */
public interface NoticeChannel {
    void publish(String text);
}
