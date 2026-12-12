/**
 * One item in the hero's bag. Right now the only items are healing potions,
 * but anything with a name and a heal amount fits here.
 */
public class Item {
    private String name;
    private int healAmount;

    public Item(String name, int healAmount) {
        this.name = name;
        this.healAmount = healAmount;
    }

    public String getName() {
        return name;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public boolean isPotion() {
        return healAmount > 0;
    }
}
