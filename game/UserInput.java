import java.util.Scanner;

public class UserInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static boolean yesNo() {
        while (true) {
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Invalid input. Please enter Y or N.");
        }
    }

    public static String choice(String... allowed) {
        while (true) {
            String input = scanner.nextLine().trim().toUpperCase();
            for (String a : allowed) {
                if (input.equals(a)) return input;
            }
            System.out.print("Invalid input. Choose one of: ");
            for (String a : allowed) System.out.print("[" + a + "]");
            System.out.println();
        }
    }
    public static String raw() {
        return scanner.nextLine();
    }
}