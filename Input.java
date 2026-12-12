import java.util.Scanner;

/**
 * Reads menu choices from the console.
 *
 * This is the input check from the original version of the game (do-while
 * loop + try-catch for NumberFormatException), moved into one method so every
 * menu in the game can reuse it.
 */
public class Input {

    // Keeps asking until the player types a whole number from min to max.
    public static int readChoice(Scanner scr, String prompt, int min, int max) {
        int choice = min - 1;
        do {
            System.out.println(prompt);
            if (!scr.hasNext()) {
                // happens if the input runs out (for example when input is piped in)
                System.out.println("No more input. Goodbye, hero.");
                System.exit(0);
            }
            String text = scr.next();
            try {
                choice = Integer.parseInt(text);
                if (choice < min || choice > max) {
                    System.out.println("enter a number from " + min + " to " + max);
                }
            } catch (NumberFormatException ex) {
                System.out.println("Ensure only numbers are entered");
                choice = min - 1;
            }
        } while (choice < min || choice > max);
        return choice;
    }
}
