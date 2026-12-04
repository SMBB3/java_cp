package tavern.news;

/** [Bridge: ConcreteImplementor] доска объявлений. */
public class BoardChannel implements NoticeChannel {
    @Override
    public void publish(String text) {
        System.out.println("[Bridge] На доске объявлений: " + text);
    }
}
