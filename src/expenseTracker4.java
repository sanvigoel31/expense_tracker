import java.util.ArrayList;
import java.util.Scanner;

public class expenseTracker4 {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Double> amounts = new ArrayList<>();

    static void showMenu() {
        System.out.println("\n1. Add  2. List  3. Total  4. Exit");
        System.out.print("Choose: ");
    }

    static int readChoice() {
        int choice = scanner.nextInt();
        scanner.nextLine();   // consume leftover Enter
        return choice;
    }

    static void addExpense() {
        System.out.print("Name: ");
        names.add(scanner.nextLine());

        System.out.print("Amount: ");
        amounts.add(scanner.nextDouble());
        scanner.nextLine();   // consume leftover Enter
    }

    static void listExpenses() {
        if (names.isEmpty()) {
            System.out.println("No expenses recorded.");
        } else {
            for (int i = 0; i < names.size(); i++) {
                System.out.println((i + 1) + ". " + names.get(i) + " - " + amounts.get(i));
            }
        }
    }

    static void showTotal() {
        double total = 0;
        for (double a : amounts) {
            total += a;
        }
        System.out.println("Total: " + total);
    }

    public static void main(String[] args) {
        int choice = 0;

        while (choice != 4) {
            showMenu();
            choice = readChoice();

            if (choice == 1) {
                addExpense();
            } else if (choice == 2) {
                listExpenses();
            } else if (choice == 3) {
                showTotal();
            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Please choose 1 to 4.");
            }
        }

        scanner.close();
    }
}