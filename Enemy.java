import java.util.Random;

/**
 * Anything the hero fights.
 *
 * Also extends GameCharacter, and adds the XP and gold you get for winning.
 * The static methods at the bottom build the enemies from the siege.
 */
public class Enemy extends GameCharacter {
    private int xpReward;
    private int goldReward;
    private String taunt;

    public Enemy(String name, int maxHp, int attack, int defense, int xpReward, int goldReward, String taunt) {
        super(name, maxHp, attack, defense);
        this.xpReward = xpReward;
        this.goldReward = goldReward;
        this.taunt = taunt;
    }

    // Enemies hit for their attack stat plus 0-2.
    @Override
    public int rollAttack(Random rng) {
        return getAttack() + rng.nextInt(3);
    }

    // Picks one of the three siege enemies. They get a bit tougher
    // for every level the hero has gained.
    public static Enemy randomEnemy(int heroLevel, Random rng) {
        int bonus = heroLevel - 1;
        int pick = rng.nextInt(3);
        if (pick == 0) {
            return new Enemy("Goblin Raider", 18 + bonus * 4, 5 + bonus, 1, 12, 5,
                    "It cackles and waves a rusty dagger.");
        } else if (pick == 1) {
            return new Enemy("Skeleton Archer", 15 + bonus * 4, 6 + bonus, 0, 14, 6,
                    "Bones rattle as it draws its bow.");
        }
        return new Enemy("Siege Wolf", 22 + bonus * 4, 4 + bonus, 2, 15, 4,
                "It bares its teeth and circles you.");
    }

    // The final boss.
    public static Enemy warlord() {
        return new Enemy("Warlord of the Siege", 55, 8, 3, 50, 40,
                "The one who laid siege to Kumalala steps out of the smoke.");
    }

    public int getXpReward() {
        return xpReward;
    }

    public int getGoldReward() {
        return goldReward;
    }

    public String getTaunt() {
        return taunt;
    }
}
