import java.util.*;

public class MainClass {
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        // Create sample accounts
        Map<Integer, Account> accounts = new HashMap<>();
        accounts.put(123456789, new Account(123456789, 1234, 1000.0));
        accounts.put(987654321, new Account(987654321, 4321, 5000.0));

        System.out.println("----- Welcome to ATM Machine -----");

        Account account = authenticate(accounts);

        if (account != null) {
            AtmOperationInterf op = new AtmOperationImpl(account);
            runAtm(op);
        }

        in.close();
    }

    private static Account authenticate(Map<Integer, Account> accounts) {
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Enter ATM Number: ");
            int atmNumber = getValidInt();
            System.out.print("Enter PIN: ");
            int pin = getValidInt();

            Account acc = accounts.get(atmNumber);

            if (acc != null && !acc.isLocked() && acc.getPin() == pin) {
                return acc;
            } else {
                attempts++;
                System.out.println("Incorrect ATM Number or PIN. Attempts left: " + (3 - attempts));
            }
        }

        System.out.println(" Your account has been locked due to 3 incorrect attempts.");
        // Lock the account if exists
        accounts.values().forEach(acc -> {
            if (acc.getAccountNumber() != 0 && acc.getPin() != 0) {
                acc.lockAccount();
            }
        });
        return null;
    }

    private static void runAtm(AtmOperationInterf op) {
        while (true) {
            printMenu();
            int choice = getValidInt();
            switch (choice) {
                case 1 -> op.viewBalance();
                case 2 -> {
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = getValidDouble();
                    op.withdrawAmount(withdrawAmount);
                }
                case 3 -> {
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = getValidDouble();
                    op.depositAmount(depositAmount);
                }
                case 4 -> op.viewMiniStatement();
                case 5 -> {
                    System.out.println("Collect your card.\nThank you for using ATM!");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n------------------------");
        System.out.println("1. View Balance");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Mini Statement");
        System.out.println("5. Exit");
        System.out.println("------------------------");
    }

    private static int getValidInt() {
        while (!in.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            in.next();
        }
        return in.nextInt();
    }

    private static double getValidDouble() {
        while (!in.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid amount: ");
            in.next();
        }
        return in.nextDouble();
    }

}
