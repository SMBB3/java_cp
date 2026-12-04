package tavern.storage;

/** [Proxy: RealSubject] настоящий склад еды. */
public class RealStorage implements Storage {
    private int amount;

    public RealStorage(int amount) {
        this.amount = amount;
    }

    public void setAmount(int amount) { this.amount = amount; }

    @Override
    public int getAmount() { return amount; }

    @Override
    public int take(int requested) {
        int taken = Math.min(requested, amount);
        amount = amount - taken;
        return taken;
    }

    @Override
    public void add(int added) {
        amount = amount + added;
    }
}
