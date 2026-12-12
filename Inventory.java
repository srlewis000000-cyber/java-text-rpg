import java.util.ArrayList;

/**
 * The hero's bag. It's an ArrayList of Item objects that the rest of the game
 * can only reach through these methods.
 */
public class Inventory {
    private ArrayList<Item> items = new ArrayList<Item>();

    public void addItem(Item item) {
        items.add(item);
    }

    // Removes the first potion in the bag and returns it,
    // or returns null if there are no potions left.
    public Item takePotion() {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).isPotion()) {
                return items.remove(i);
            }
        }
        return null;
    }

    public int countPotions() {
        int count = 0;
        for (Item item : items) {
            if (item.isPotion()) {
                count++;
            }
        }
        return count;
    }

    public void print() {
        if (items.isEmpty()) {
            System.out.println("Bag: empty");
        } else {
            System.out.println("Bag: " + countPotions() + " healing potion(s)");
        }
    }
}
