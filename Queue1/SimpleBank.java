package Queue1;

import java.util.Scanner;

class BankAccount {
    private String name;
    private String accNo;
    private double balance;

    // Constructor
    BankAccount(String n, String a, double b) {
        name = n;
        accNo = a;
        balance = b;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Amount deposited successfully!");
            System.out.println("💰 Updated Balance: " + balance);
        } else {
            System.out.println("⚠ Invalid deposit amount!");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("✅ Amount withdrawn successfully!");
            System.out.println("💰 Updated Balance: " + balance);
        } else if (amount > balance) {
            System.out.println("⚠ Insufficient balance!");
        } else {
            System.out.println("⚠ Invalid withdrawal amount!");
        }
    }

    void display() {
        System.out.println("\n----- Account Details -----");
        System.out.println("👤 Account Holder: " + name);
        System.out.println("🏦 Account Number: " + accNo);
        System.out.println("💰 Current Balance: " + balance);
        System.out.println("----------------------------");
    }
}

public class SimpleBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNo = sc.next();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(name, accNo, balance);

        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double d = sc.nextDouble();
                    account.deposit(d);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double w = sc.nextDouble();
                    account.withdraw(w);
                    break;

                case 3:
                    account.display();
                    break;

                case 4:
                    System.out.println("🙏 Thank you for using our banking system!");
                    break;

                default:
                    System.out.println("⚠ Invalid choice! Please try again.");
            }
        } while (choice != 4);

        sc.close();

    }
}
