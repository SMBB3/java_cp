package tavern.storage;

/** [Proxy: Subject] общий интерфейс склада для реального объекта и заместителя. */
public interface Storage {
    int getAmount();

    int take(int amount);

    void add(int amount);
}
