import java.util.Random;

/**
 * Base class for anything that can fight: the hero and every enemy.
 *
 * The fields are private, so other classes can't change HP or stats directly.
 * They have to go through the methods below (takeDamage, heal, the setters),
 * which keep the numbers in a valid range.
 *
 * It's abstract because there is no "plain" character in the game. Every
 * character is either a Hero or an Enemy, and each one attacks differently.
 *
 * (Called GameCharacter instead of Character so it doesn't clash with
 * Java's built-in java.lang.Character class.)
 */
public abstract class GameCharacter {
    private String name;
    private int maxHp;
    private int hp;
    private int attack;
    private int defense;

    public GameCharacter(String name, int maxHp, int attack, int defense) {
        this.name = name;
        this.maxHp = maxHp;
        this.hp = maxHp; // everyone starts at full health
        this.attack = attack;
        this.defense = defense;
    }

    // Each subclass decides how much damage one of its attacks does.
    public abstract int rollAttack(Random rng);

    // Defense blocks part of the hit, but every hit does at least 1 damage.
    // Returns the damage that actually landed so the game can print it.
    public int takeDamage(int amount) {
        int damage = amount - defense;
        if (damage < 1) {
            damage = 1;
        }
        hp = hp - damage;
        if (hp < 0) {
            hp = 0;
        }
        return damage;
    }

    // Heals without going over max HP. Returns how much was actually healed.
    public int heal(int amount) {
        int before = hp;
        hp = Math.min(maxHp, hp + amount);
        return hp - before;
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public String healthBar() {
        return "HP " + hp + "/" + maxHp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    // The setters are protected: only subclasses (like Hero when it levels up)
    // can change stats. They also refuse values that make no sense.
    protected void setMaxHp(int maxHp) {
        if (maxHp > 0) {
            this.maxHp = maxHp;
        }
    }

    protected void setAttack(int attack) {
        if (attack >= 0) {
            this.attack = attack;
        }
    }

    protected void setDefense(int defense) {
        if (defense >= 0) {
            this.defense = defense;
        }
    }
}
