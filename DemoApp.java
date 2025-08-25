import java.util.Scanner;

public class DemoApp {

    // Intentional: Hardcoded password (Security Vulnerability)
    private static final String PASSWORD = "12345";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Bug: Unused variable (Code Smell)
        int unusedVariable = 42;

        // Bug: Null pointer risk (Potential Bug)
        String name = null;
        if (name.equals("SonarQube")) {  // Will cause NullPointerException
            System.out.println("Welcome SonarQube!");
        }

        // Hardcoded password check (Security Issue)
        System.out.print("Enter password: ");
        String input = scanner.nextLine();
        if (input.equals(PASSWORD)) {
            System.out.println("Access granted!");
        } else {
            System.out.println("Access denied!");
        }

        // Infinite loop (Code Smell)
        while (true) {
            System.out.println("Running forever...");
            break; // useless break for demo
        }

        scanner.close();
    }
}