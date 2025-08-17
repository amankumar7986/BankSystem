import java.util.*;

class Account {
    String name;
    double balance;

    Account(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amt) {
        balance += amt;
    }

    boolean withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            return true;
        }
        return false;
    }

    void showDetails() {
        System.out.printf("Account Holder: %s | Balance: %.2f\n", name, balance);
    }
}

public class BankSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account\n2. Deposit\n3. Withdraw\n4. Show All Accounts\n5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> showAll();
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid option");
            }
        } while (choice != 5);
    }

    static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble(); sc.nextLine();
        accounts.add(new Account(name, balance));
        System.out.println("Account created.");
    }

    static void deposit() {
        Account acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble(); sc.nextLine();
            acc.deposit(amt);
            System.out.println("Amount deposited.");
        }
    }

    static void withdraw() {
        Account acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble(); sc.nextLine();
            if (acc.withdraw(amt)) {
                System.out.println("Amount withdrawn.");
            } else {
                System.out.println("Insufficient balance.");
            }
        }
    }

    static void showAll() {
        for (Account acc : accounts) {
            acc.showDetails();
        }
    }

    static Account findAccount() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        for (Account acc : accounts) {
            if (acc.name.equalsIgnoreCase(name)) {
                return acc;
            }
        }
        System.out.println("Account not found.");
        return null;
    }
}
