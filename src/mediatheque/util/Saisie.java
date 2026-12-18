package mediatheque.util;

import java.util.Scanner;

// Final utility class: prevents inheritance since it only contains static input helpers.
public final class Saisie {

    private static final Scanner scanner = new Scanner(System.in);

    // Private constructor: prevents creating an instance of Saisie (we only call Saisie.lireEntier(...)).
    private Saisie() {
    }

    public static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public static int lireEntierPositif(String message) {
        while (true) {
            int value = lireEntier(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Invalid input. Please enter a positive integer (> 0).");
        }
    }

    public static String lireTexte(String message) {
        while (true) {
            System.out.print(message);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Invalid input. Text cannot be empty.");
        }
    }

    public static String lireEmail(String message) {
        while (true) {
            String email = lireTexte(message);
            if (email.contains("@") && email.indexOf("@") > 0 && email.indexOf("@") < email.length() - 1) {
                return email;
            }
            System.out.println("Invalid email. Please enter an email containing '@'.");
        }
    }

    // Waits for the user to press Enter (Saisie is the only class that reads the keyboard).
    public static void attendreEntree(String message) {
        System.out.print(message);
        scanner.nextLine();
    }
}
