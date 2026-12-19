public abstract class Compartment {
    private static int nextId = 1;
    private final int id = nextId++;
    public int getId() {
        return id;
    }
    public abstract String getStatus();
}
