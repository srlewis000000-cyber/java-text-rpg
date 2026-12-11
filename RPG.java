import java.util.Scanner;

public class RPG {
    public static void main(String[] args) {
        // declare vars and costs
        String strHeroName;
        Scanner scr = new Scanner(System.in); // for console reading
        int lineage = 0;
        int role = 0;
        String strlineage;
        String strRole;

        // Welcome users to game
        System.out.println("Welcome to Adventure RPG\nA CIS 240 Original Production");
        // give some brief backstory
        System.out.println("The Kingdom of kumalala is under siege.\nA hero must rise from the ashes to right the wrongs of this troubled land");
        System.out.println("Enter your name, hero");
        strHeroName = scr.next(); // reads from console as string

        do {
            try {
                System.out.println("Enter " + strHeroName + "'s lineage: 1-ELF, 2-ORC, 3-HUMAN");
                strlineage = scr.next();
                lineage = Integer.parseInt(strlineage);

                if (lineage == 1) {
                    System.out.println("The elves have been effective magicians since the dawn of time");
                } else if (lineage == 2) {
                    System.out.println("The orcs are a formidable melee class");
                } else if (lineage == 3) {
                    System.out.println("Humans are well balanced in abilities");
                } else {
                    System.out.println("enter 1,2,or 3");
                }
            } catch (NumberFormatException ex) {
                System.out.println("enter 1,2,or 3");
            }
        } while (lineage < 1 || lineage > 3);

        do {
            try {
                System.out.println("Enter " + strHeroName + "'s role. 1-FIGHTER, 2-MAGE, 3-ROGUE");
                strRole = scr.next();
                role = Integer.parseInt(strRole);

                if (role == 1) {
                    System.out.println("shiver me timbers");
                } else if (role == 2) {
                    System.out.println("fire ball type shi i see you");
                } else if (role == 3) {
                    System.out.println("dont pick my pocket");
                } else {
                    System.out.println("enter 1,2,or 3");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Ensure only numbers are entered");
            }
        } while (role < 1 || role > 3);

        scr.close();
    }
}