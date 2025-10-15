import java.util.Scanner;

/**
 * BankAccountDemo class for Lab 6 Part 2.
 * Allows user to create bank accounts and perform deposits/withdrawals
 * using either whole-dollar or currency amounts.
 *
 * @author Alessandro Greco
 * @version 1.0
 */
public class BankAccountDemo {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        int choice;

        // Ask user until they type 1 or 2
        do {
            System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
            while (!keyboard.hasNextInt()) {
                keyboard.next(); // skip invalid input
                System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
            }
            choice = keyboard.nextInt();
        } while (choice != 1 && choice != 2);

        // Call the correct version based on user choice
        if (choice == 1) {
            useWholeDollarMode();
        } else {
            useCurrencyMode();
        }
    }

    /**
     * Whole-dollar mode: uses int values for all transactions.
     */
    public static void useWholeDollarMode() {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter account name: ");
        String name = in.nextLine();

        System.out.print("Enter starting balance (whole dollars): ");
        int startBal = in.nextInt();

        BankAccount acct = new BankAccount(name, startBal);
        System.out.println();
        acct.display();

        String choice;
        do {
            System.out.print("Enter D to deposit, W to withdraw, or Q to quit: ");
            choice = in.next().trim();

            if (choice.equalsIgnoreCase("D")) {
                System.out.print("Amount to DEPOSIT (whole dollars): ");
                int amt = in.nextInt();
                acct.deposit(amt);
                acct.display();
            } else if (choice.equalsIgnoreCase("W")) {
                System.out.print("Amount to WITHDRAW (whole dollars): ");
                int amt = in.nextInt();
                acct.withdraw(amt);
                acct.display();
            }
        } while (!choice.equalsIgnoreCase("Q"));

        System.out.println("\nFinal (whole-dollar) account state:");
        acct.display();
    }

    /**
     * Currency mode: uses double values for all transactions.
     */
    public static void useCurrencyMode() {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter account name: ");
        String name = in.nextLine();

        System.out.print("Enter starting balance (currency, e.g., 250.75): ");
        double startBal = in.nextDouble();

        BankAccount acct = new BankAccount(name, startBal);
        System.out.println();
        acct.display();

        String choice;
        do {
            System.out.print("Enter D to deposit, W to withdraw, or Q to quit: ");
            choice = in.next().trim();

            if (choice.equalsIgnoreCase("D")) {
                System.out.print("Amount to DEPOSIT (currency): ");
                double amt = in.nextDouble();
                acct.deposit(amt);
                acct.display();
            } else if (choice.equalsIgnoreCase("W")) {
                System.out.print("Amount to WITHDRAW (currency): ");
                double amt = in.nextDouble();
                acct.withdraw(amt);
                acct.display();
            }
        } while (!choice.equalsIgnoreCase("Q"));

        System.out.println("\nFinal (currency) account state:");
        acct.display();
    }
}
