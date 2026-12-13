import java.util.ArrayList;
import java.util.Scanner;

public class ATMManagementSystem {

    static Scanner scanner = new Scanner(System.in);

    static String accountHolder = "Sankar";
    static String pin = "1234";
    static double balance = 5000.00;
    static ArrayList<String> transactions = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("     ATM MANAGEMENT SYSTEM");
        System.out.println("=================================");

        if (login()) {
            showMenu();
        } else {
            System.out.println("Too many wrong PIN attempts.");
            System.out.println("Your account is blocked.");
        }
    }

    static boolean login() {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter your 4-digit PIN: ");
            String enteredPin = scanner.nextLine();

            if (enteredPin.equals(pin)) {
                System.out.println("Login successful. Welcome " + accountHolder + "!");
                return true;
            } else {
                System.out.println("Wrong PIN. Attempts left: " + (3 - attempt));
            }
        }
        return false;
    }

    static void showMenu() {
        int choice;

        do {
            System.out.println("\n---------- ATM MENU ----------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    miniStatement();
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 5);
    }

    static void checkBalance() {
        System.out.println("Your current balance is: Rs. " + balance);
    }

    static void depositMoney() {
        System.out.print("Enter amount to deposit: Rs. ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (amount > 0) {
            balance = balance + amount;
            transactions.add("Deposited: Rs. " + amount);
            System.out.println("Money deposited successfully.");
            System.out.println("New balance: Rs. " + balance);
        } else {
            System.out.println("Invalid amount.");
        }
    }

    static void withdrawMoney() {
        System.out.print("Enter amount to withdraw: Rs. ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            transactions.add("Withdrawn: Rs. " + amount);
            System.out.println("Please collect your cash.");
            System.out.println("New balance: Rs. " + balance);
        }
    }

    static void miniStatement() {
        System.out.println("\n------- MINI STATEMENT -------");

        if (transactions.isEmpty()) {
            System.out.println("No transactions made yet.");
        } else {
            for (String transaction : transactions) {
                System.out.println(transaction);
            }
        }

        System.out.println("Available balance: Rs. " + balance);
    }
}