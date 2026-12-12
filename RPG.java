import java.util.Random;
import java.util.Scanner;

/**
 * Adventure RPG: the Kingdom of Kumalala is under siege.
 *
 * main() runs the story intro, character creation (name, lineage, role)
 * and the game loop: three fights in the siege camp, then the Warlord.
 */
public class RPG {
    public static final int BATTLES_BEFORE_BOSS = 3;
    public static final int POTION_COST = 10;

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in); // for console reading
        Random rng = makeRandom(args);

        // Welcome users to game
        System.out.println("Welcome to Adventure RPG\nA CIS 240 Original Production");
        // give some brief backstory
        System.out.println("The Kingdom of Kumalala is under siege.\nA hero must rise from the ashes to right the wrongs of this troubled land");
        System.out.println("Enter your name, hero");
        String strHeroName = scr.next(); // reads from console as string

        String lineage = chooseLineage(scr, strHeroName);
        String role = chooseRole(scr, strHeroName);

        Hero hero = new Hero(strHeroName, lineage, role);
        System.out.println();
        hero.printStats();
        System.out.println();
        System.out.println("The siege camp lies ahead. Win " + BATTLES_BEFORE_BOSS
                + " fights to reach the Warlord's tent.");

        int battlesWon = 0;
        boolean quit = false;

        // Between fights the player decides what to do next.
        while (!quit && hero.isAlive() && battlesWon < BATTLES_BEFORE_BOSS) {
            System.out.println();
            int choice = Input.readChoice(scr, "What next? 1-March on, 2-Check stats and bag, 3-Buy a potion ("
                    + POTION_COST + " gold), 4-Quit", 1, 4);
            if (choice == 1) {
                Enemy enemy = Enemy.randomEnemy(hero.getLevel(), rng);
                Battle battle = new Battle(hero, enemy, scr, rng, true);
                String result = battle.fight();
                if (result.equals("WON")) {
                    battlesWon++;
                    giveRewards(hero, enemy, rng);
                    System.out.println("Fights won: " + battlesWon + "/" + BATTLES_BEFORE_BOSS);
                }
            } else if (choice == 2) {
                hero.printStats();
            } else if (choice == 3) {
                buyPotion(hero);
            } else {
                quit = true;
            }
        }

        // Final boss: no running away from this one.
        if (!quit && hero.isAlive()) {
            System.out.println();
            System.out.println("You reach the Warlord's tent.");
            Enemy boss = Enemy.warlord();
            Battle bossBattle = new Battle(hero, boss, scr, rng, false);
            if (bossBattle.fight().equals("WON")) {
                giveRewards(hero, boss, rng);
                System.out.println();
                System.out.println("The siege is broken. The Kingdom of Kumalala is free, thanks to " + hero.getName() + ".");
                hero.printStats();
            }
        }

        if (!hero.isAlive()) {
            System.out.println();
            System.out.println(hero.getName() + " has fallen. The kingdom of Kumalala lives on... for now.");
        } else if (quit) {
            System.out.println("You head home. Kumalala will have to wait for another hero.");
        }

        scr.close();
    }

    // Same lineage choices and flavor text as the original version.
    private static String chooseLineage(Scanner scr, String strHeroName) {
        int lineage = Input.readChoice(scr, "Enter " + strHeroName + "'s lineage: 1-ELF, 2-ORC, 3-HUMAN", 1, 3);
        if (lineage == 1) {
            System.out.println("The elves have been effective magicians since the dawn of time");
            return "Elf";
        } else if (lineage == 2) {
            System.out.println("The orcs are a formidable melee class");
            return "Orc";
        }
        System.out.println("Humans are well balanced in abilities");
        return "Human";
    }

    // Same role choices as the original version.
    private static String chooseRole(Scanner scr, String strHeroName) {
        int role = Input.readChoice(scr, "Enter " + strHeroName + "'s role. 1-FIGHTER, 2-MAGE, 3-ROGUE", 1, 3);
        if (role == 1) {
            System.out.println("Shiver me timbers");
            return "Fighter";
        } else if (role == 2) {
            System.out.println("Fireballs at the ready. Stand back");
            return "Mage";
        }
        System.out.println("Don't pick my pocket");
        return "Rogue";
    }

    // XP and gold for winning, plus a 1 in 4 chance the enemy dropped a potion.
    private static void giveRewards(Hero hero, Enemy enemy, Random rng) {
        hero.gainXp(enemy.getXpReward());
        hero.addGold(enemy.getGoldReward());
        System.out.println("You find " + enemy.getGoldReward() + " gold.");
        if (rng.nextInt(4) == 0) {
            hero.getInventory().addItem(new Item("Healing Potion", 15));
            System.out.println("It dropped a Healing Potion!");
        }
    }

    private static void buyPotion(Hero hero) {
        if (hero.spendGold(POTION_COST)) {
            hero.getInventory().addItem(new Item("Healing Potion", 15));
            System.out.println("You buy a Healing Potion. Gold left: " + hero.getGold());
        } else {
            System.out.println("Not enough gold. You have " + hero.getGold() + ".");
        }
    }

    // Lets you replay the exact same run by passing a number: java RPG 42
    private static Random makeRandom(String[] args) {
        if (args.length > 0) {
            try {
                return new Random(Long.parseLong(args[0]));
            } catch (NumberFormatException ex) {
                System.out.println("That seed isn't a number, so this run is random.");
            }
        }
        return new Random();
    }
}
