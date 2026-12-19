import java.util.Scanner;

public class expenseTracker1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter expense name: ");
        String name = scanner.nextLine();

        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        System.out.println("You added: " + name + " for " + amount);
        scanner.close();
    }
}