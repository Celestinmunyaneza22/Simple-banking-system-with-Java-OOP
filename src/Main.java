
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Base class: BankAccount
class BankAccount {
    private static int accountCounter = 1000;
    protected int accountNumber;
    protected String accountHolder;
    protected double balance;

    // Constructor
    public BankAccount(String name, double initialDeposit) {
        this.accountHolder = name;
        this.balance = initialDeposit;
        this.accountNumber = accountCounter++;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited $" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew $" + amount);
        } else {
            System.out.println("Insufficient funds!");
        }
    }

    public void displayBalance() {
        System.out.printf("%s's Account #%d Balance: $%.2f\n", accountHolder, accountNumber, balance);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    protected double getBalance() {
        return balance;
    }

    public void saveToFile() {
        try (FileWriter writer = new FileWriter("account_" + accountNumber + ".txt")) {
            writer.write("Account Holder: " + accountHolder + "\n");
            writer.write("Account Number: " + accountNumber + "\n");
            writer.write("Balance: $" + String.format("%.2f", balance) + "\n");
            System.out.println("Account saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving account to file: " + e.getMessage());
        }
    }
}

// Derived class: SavingsAccount
class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String name, double initialDeposit, double rate) {
        super(name, initialDeposit);
        this.interestRate = rate;
    }

    public void addInterest() {
        double interest = (interestRate / 100) * balance;
        balance += interest;
        System.out.printf("Interest of $%.2f added at %.2f%% rate.\n", interest, interestRate);
    }
}

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        BankAccount account = loginSystem();

        int choice;
        do {
            printMenu();
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter amount to deposit: $");
                    double amount = scanner.nextDouble();
                    account.deposit(amount);
                }
                case 2 -> {
                    System.out.print("Enter amount to withdraw: $");
                    double amount = scanner.nextDouble();
                    account.withdraw(amount);
                }
                case 3 -> account.displayBalance();
                case 4 -> {
                    if (account instanceof SavingsAccount savings) {
                        savings.addInterest();
                    } else {
                        System.out.println("Interest calculation only available for Savings Account.");
                    }
                }
                case 5 -> account.saveToFile();
                case 0 -> System.out.println("Exiting. Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
            System.out.println();

        } while (choice != 0);
    }

    // Simple login / account creation
    public static BankAccount loginSystem() {
        System.out.println("Welcome to the Simple Bank System");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter initial deposit amount: $");
        double deposit = scanner.nextDouble();

        System.out.print("Choose account type (1 - Regular, 2 - Savings): ");
        int type = scanner.nextInt();

        if (type == 2) {
            System.out.print("Enter interest rate (e.g. 5 for 5%): ");
            double rate = scanner.nextDouble();
            System.out.println("Savings account created successfully.\n");
            return new SavingsAccount(name, deposit, rate);
        } else {
            System.out.println("Regular bank account created successfully.\n");
            return new BankAccount(name, deposit);
        }
    }

    // Menu
    public static void printMenu() {
        System.out.println("==== Bank Menu ====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Add Interest (Savings Only)");
        System.out.println("5. Save Account to File");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }
}
