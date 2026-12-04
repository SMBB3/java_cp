package tavern.queue;

import java.util.List;

/** [Iterator: ConcreteIterator] идёт по всем гостям по порядку. */
public class QueueIterator<T> implements GuestIterator<T> {
    private final List<T> items;
    private int position = 0;

    public QueueIterator(List<T> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() { return position < items.size(); }

    @Override
    public T next() {
        T item = items.get(position);
        position++;
        return item;
    }
}
