
package simpleatm;
import java.util.Scanner;
public class Simpleatm {

    public static void main(String[] args) {
   Scanner input = new Scanner(System.in);

        double balance = 1000.0;
        int choice;

        do {
            System.out.println("\n=== Simple ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.printf("Current Balance: %.2f%n", balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = input.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.printf("Deposited successfully. New Balance: %.2f%n", balance);
                    } else {
                        System.out.println("Invalid amount. Must be greater than 0.");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = input.nextDouble();
                    if (withdraw <= 0) {
                        System.out.println("Invalid amount. Must be greater than 0.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        balance -= withdraw;
                        System.out.printf("Withdrawn successfully. New Balance: %.2f%n", balance);
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Simple ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-4.");
            }
        } while (choice != 4);

        input.close();
    }
}
