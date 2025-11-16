import java.util.Scanner;

public class ConsoleHelper {
    private static final Scanner scanner = new Scanner(System.in);

    public static String ask(String prompt) {
        System.out.print(" " + prompt + " ");
        return scanner.nextLine().trim();
    }

    public static int askInt(String prompt) {
        while (true) {
            try {
                System.out.print(" " + prompt + " ");
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                printError("Enter a number!");
            }
        }
    }

    public static void print(String message) {
        System.out.println(message);
    }

    public static void printError(String message) {
        System.err.println(" [ERROR] " + message);
    }

    public static void divider() {
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
}