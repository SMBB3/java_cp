package tavern.storage;

/** [Proxy: Proxy] защитный заместитель: брать и класть еду может только персонал. */
public class StorageProxy implements Storage {
    private final Storage real;
    private final String role;

    public StorageProxy(Storage real, String role) {
        this.real = real;
        this.role = role;
    }

    private boolean isAllowed(String action) {
        boolean allowed = role.equals("STAFF");
        if (allowed) {
            System.out.println("[Proxy] Роль " + role + ": доступ к складу разрешён (" + action + ")");
        } else {
            System.out.println("[Proxy] Роль " + role + ": ОТКАЗ в доступе к складу (" + action + ")");
        }
        return allowed;
    }

    @Override
    public int getAmount() { return real.getAmount(); }

    @Override
    public int take(int amount) {
        if (!isAllowed("взять еду")) {
            return 0;
        }
        return real.take(amount);
    }

    @Override
    public void add(int amount) {
        if (isAllowed("положить еду")) {
            real.add(amount);
        }
    }
}
