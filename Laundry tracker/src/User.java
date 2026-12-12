
public abstract class User {
    private final int id;      // set once, never changed
    private String name;

    protected User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract void showProfile();
}
