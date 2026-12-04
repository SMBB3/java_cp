package tavern.observer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** [Observer: ConcreteObserver] бухгалтер записывает все события в книгу. */
public class AccountantObserver implements TavernObserver {
    private final List<String> book = new ArrayList<>();

    @Override
    public void update(String event) {
        book.add(event);
        System.out.println("[Observer] Бухгалтер записал событие номер " + book.size() + ": " + event);
    }

    public List<String> getBook() { return Collections.unmodifiableList(book); }
}
