import java.util.ArrayList;
import java.util.List;

public class Inventory {
    public static final int DEFAULT_CAPACITY = 5;

    private final List<String> items = new ArrayList<>();
    private int capacity = DEFAULT_CAPACITY;

    public boolean add(String item) {
        if (items.size() >= capacity) {
            System.out.println("Your backpack is full (" + items.size() + "/" + capacity + "). You can't carry more.");
            return false;
        }
        items.add(item);
        System.out.println("Picked up: " + item + "  (" + items.size() + "/" + capacity + ")");
        return true;
    }

    public boolean has(String item) { return items.contains(item); }
    public void remove(String item) { items.remove(item); }
    public int size() { return items.size(); }

    public void increaseCapacity(int amount) {
        capacity += amount;
        System.out.println("Backpack capacity increased to " + capacity + ".");
    }
}
