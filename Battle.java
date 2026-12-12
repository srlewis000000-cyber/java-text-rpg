import java.util.Random;
import java.util.Scanner;

/**
 * One fight between the hero and an enemy.
 *
 * Turn-based: the hero picks an action, then the enemy attacks back,
 * and that repeats until one of them is out of HP (or the hero runs away).
 */
public class Battle {
    private Hero hero;
    private Enemy enemy;
    private Scanner scr;
    private Random rng;
    private boolean canRun;

    public Battle(Hero hero, Enemy enemy, Scanner scr, Random rng, boolean canRun) {
        this.hero = hero;
        this.enemy = enemy;
        this.scr = scr;
        this.rng = rng;
        this.canRun = canRun;
    }

    // Plays the whole fight and returns "WON", "LOST" or "RAN".
    public String fight() {
        System.out.println();
        System.out.println(enemy.getName() + " appears! " + enemy.getTaunt());
        hero.resetSpecialUses();
        int turn = 1;

        while (hero.isAlive() && enemy.isAlive()) {
            System.out.println();
            System.out.println("--- Turn " + turn + " ---");
            System.out.println(hero.getName() + " " + hero.healthBar() + "   |   "
                    + enemy.getName() + " " + enemy.healthBar());

            boolean ranAway = heroTurn();
            if (ranAway) {
                return "RAN";
            }
            if (enemy.isAlive()) {
                enemyTurn();
            }
            turn++;
        }

        if (hero.isAlive()) {
            System.out.println("You defeated the " + enemy.getName() + "!");
            return "WON";
        }
        return "LOST";
    }

    // The hero's half of the turn. Loops until the player picks an action
    // that actually uses up the turn. Returns true only if the hero escaped.
    private boolean heroTurn() {
        boolean turnUsed = false;
        while (!turnUsed) {
            String menu = "Choose: 1-Attack, 2-" + hero.getSpecialName() + " (" + hero.getSpecialUses()
                    + " left), 3-Drink potion (" + hero.getInventory().countPotions() + " left), 4-Run";
            int choice = Input.readChoice(scr, menu, 1, 4);

            if (choice == 1) {
                int damage = enemy.takeDamage(hero.rollAttack(rng));
                System.out.println("You hit the " + enemy.getName() + " for " + damage + " damage.");
                turnUsed = true;
            } else if (choice == 2) {
                if (!hero.canUseSpecial()) {
                    System.out.println("You're out of energy for that. Pick something else.");
                } else {
                    int damage = enemy.takeDamage(hero.rollSpecial(rng));
                    System.out.println(hero.getSpecialName() + "! It does " + damage + " damage.");
                    turnUsed = true;
                }
            } else if (choice == 3) {
                Item potion = hero.getInventory().takePotion();
                if (potion == null) {
                    System.out.println("You don't have any potions left.");
                } else {
                    int healed = hero.heal(potion.getHealAmount());
                    System.out.println("You drink a " + potion.getName() + " and recover " + healed + " HP.");
                    turnUsed = true;
                }
            } else {
                if (!canRun) {
                    System.out.println("There's no running from this fight!");
                } else if (rng.nextInt(2) == 0) {
                    System.out.println("You got away.");
                    return true;
                } else {
                    System.out.println("You tried to run, but the " + enemy.getName() + " blocks your path.");
                    turnUsed = true;
                }
            }
        }
        return false;
    }

    private void enemyTurn() {
        int damage = hero.takeDamage(enemy.rollAttack(rng));
        System.out.println("The " + enemy.getName() + " hits you for " + damage + " damage.");
    }
}
