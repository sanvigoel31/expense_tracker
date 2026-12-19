import java.util.ArrayList;
import java.util.Scanner;
public class expenseTracker3{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> expenses= new ArrayList<>();
        while(true){
            System.out.println("Enter expense name (or done) ");
            String name = scanner.nextLine();
            if(name.equalsIgnoreCase("done")){
                break;
            }
            System.out.println("Enter amount");
            double amount = scanner.nextDouble();
            scanner.nextLine(); //consumes the left over enter key
            expenses.add(name+"-"+amount);
            if(expenses.isEmpty()) {
                System.out.println("List is empty");
            } else {
                System.out.println("Your expenses ");
                for (int i = 0;i<expenses.size();i++) {
                    System.out.println((i + 1) + "-" + expenses.get(i));
                }
                }
            }

        }

    }
