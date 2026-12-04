package tavern.news;

/** [Bridge: ConcreteImplementor] бард поёт новости. */
public class BardChannel implements NoticeChannel {
    @Override
    public void publish(String text) {
        System.out.println("[Bridge] Бард поёт: " + text);
    }
}
