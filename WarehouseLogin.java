import java.util.Scanner;

public class WarehouseLogin {
    // Example credentials, replace with a real user database as needed
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "password123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Warehouse Inventory & Order Management System ===");
        System.out.print("Enter username/email: ");
        String inputUsername = scanner.nextLine();

        System.out.print("Enter password: ");
        String inputPassword = scanner.nextLine();

        if (authenticate(inputUsername, inputPassword)) {
            System.out.println("Login successful. Welcome to the system.");
            // Proceed to dashboard or other modules here
        } else {
            System.out.println("Login failed. Incorrect username or password.");
            // Optionally allow retrial or exit
        }
        scanner.close();
    }

    private static boolean authenticate(String username, String password) {
        return USERNAME.equals(username) && PASSWORD.equals(password);
    }
}