import java.util.Random;

/**
 * The player's character.
 *
 * Extends GameCharacter, so it gets HP, attack, defense, takeDamage and heal
 * for free, then adds everything that only the hero has: a lineage and role,
 * level and XP, gold, a special move and an inventory.
 */
public class Hero extends GameCharacter {
    private String lineage;  // Elf, Orc or Human
    private String role;     // Fighter, Mage or Rogue
    private int level;
    private int xp;
    private int gold;
    private int specialUses; // special moves left in the current battle
    private Inventory inventory;

    public Hero(String name, String lineage, String role) {
        // super() has to come first, so the starting stats are worked out
        // by the static helper methods below.
        super(name, startingHp(lineage, role), startingAttack(lineage, role), startingDefense(role));
        this.lineage = lineage;
        this.role = role;
        this.level = 1;
        this.xp = 0;
        this.gold = 10;
        this.inventory = new Inventory();
        inventory.addItem(new Item("Healing Potion", 15));
        inventory.addItem(new Item("Healing Potion", 15));
    }

    // Fighters are the toughest, and orcs get a little extra on top.
    private static int startingHp(String lineage, String role) {
        int hp = 30;
        if (role.equals("Fighter")) {
            hp = hp + 10;
        }
        if (lineage.equals("Orc")) {
            hp = hp + 5;
        }
        return hp;
    }

    private static int startingAttack(String lineage, String role) {
        int attack = 6;
        if (role.equals("Fighter")) {
            attack = attack + 2;
        } else if (role.equals("Rogue")) {
            attack = attack + 1;
        }
        if (lineage.equals("Orc")) {
            attack = attack + 2; // orcs are a formidable melee class
        }
        return attack;
    }

    private static int startingDefense(String role) {
        if (role.equals("Fighter")) {
            return 3;
        } else if (role.equals("Rogue")) {
            return 2;
        }
        return 1; // Mage
    }

    // Overrides the abstract method from GameCharacter.
    // A normal hit is your attack stat plus 0-3. Rogues can land critical hits.
    @Override
    public int rollAttack(Random rng) {
        int damage = getAttack() + rng.nextInt(4);
        if (role.equals("Rogue") && rng.nextInt(4) == 0) {
            System.out.println("Critical hit!");
            damage = damage * 2;
        }
        return damage;
    }

    public String getSpecialName() {
        if (role.equals("Fighter")) {
            return "Shield Bash";
        } else if (role.equals("Mage")) {
            return "Fireball";
        }
        return "Shadow Strike";
    }

    public boolean canUseSpecial() {
        return specialUses > 0;
    }

    // Called at the start of every battle. Mages get one extra cast.
    public void resetSpecialUses() {
        if (role.equals("Mage")) {
            specialUses = 3;
        } else {
            specialUses = 2;
        }
    }

    public int getSpecialUses() {
        return specialUses;
    }

    // Special moves hit harder than a normal attack but are limited per battle.
    public int rollSpecial(Random rng) {
        int damage;
        if (role.equals("Mage")) {
            damage = getAttack() * 2 + rng.nextInt(6);
        } else if (role.equals("Fighter")) {
            damage = getAttack() + 4 + rng.nextInt(3);
        } else {
            damage = getAttack() + rng.nextInt(8);
        }
        if (lineage.equals("Elf")) {
            damage = damage + 2; // elves have been effective magicians since the dawn of time
        }
        specialUses--;
        return damage;
    }

    // Adds XP and levels up as many times as the XP allows.
    // Returns true if the hero leveled up at least once.
    public boolean gainXp(int amount) {
        if (lineage.equals("Human")) {
            amount = amount + amount / 4; // humans are balanced and learn quickly
        }
        xp = xp + amount;
        System.out.println("You gain " + amount + " XP.");
        boolean leveledUp = false;
        while (xp >= xpToNextLevel()) {
            xp = xp - xpToNextLevel();
            levelUp();
            leveledUp = true;
        }
        return leveledUp;
    }

    public int xpToNextLevel() {
        return level * 20;
    }

    private void levelUp() {
        level++;
        setMaxHp(getMaxHp() + 8);
        setAttack(getAttack() + 2);
        setDefense(getDefense() + 1);
        heal(getMaxHp()); // leveling up fully heals you
        System.out.println("*** LEVEL UP! " + getName() + " is now level " + level + " ***");
    }

    public void addGold(int amount) {
        gold = gold + amount;
    }

    // Only spends the gold if there is enough of it.
    public boolean spendGold(int amount) {
        if (amount > gold) {
            return false;
        }
        gold = gold - amount;
        return true;
    }

    public void printStats() {
        System.out.println("=== " + getName() + " the " + lineage + " " + role + " ===");
        System.out.println("Level " + level + "   XP " + xp + "/" + xpToNextLevel() + "   Gold " + gold);
        System.out.println(healthBar() + "   Attack " + getAttack() + "   Defense " + getDefense());
        System.out.println("Special move: " + getSpecialName());
        inventory.print();
    }

    public String getLineage() {
        return lineage;
    }

    public String getRole() {
        return role;
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    public int getGold() {
        return gold;
    }

    public Inventory getInventory() {
        return inventory;
    }
}
