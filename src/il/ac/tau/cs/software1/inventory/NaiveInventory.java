package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

    private static final int INITIAL_CAPACITY = 100;
    private Collectible[] items;
    private int count;

    public NaiveInventory() {
        items = new Collectible[INITIAL_CAPACITY];
        count = 0;
    }

    @Override
    public void collect(Collectible collectible){
        if (count == items.length) {
            Collectible[] expanded = new Collectible[items.length * 2];
            for (int i = 0; i < count; i++) {
                expanded[i] = items[i];
            }
            items = expanded;
        }
        items[count] = collectible;
        count++;
    }

    @Override
    public float getTotalWeight() {
        if (count > 0) {
            float total = 0.f;
            for (int i = 0; i < count; i++) {
                total += items[i].getWeight();
            }
            return total;
        }
        return 0.f;
    }

    @Override
    public int getCurrentCount() {
        if (count > 0) {
            return count;
        }
        return 0;
    }

    // Returns the array of Collectibles that is stored in the field of this class
    public Collectible[] getCollArr() {
        if (items != null) {
            return items;
        }
        return null;
    }
}
