package atm;

import java.util.Scanner;

public class AtmDriver {
    private static Scanner scanner = new Scanner(System.in);
    private static BankAccount currentCustomer;

    public static void main(String[] args) {
        customerDetails();
        while (true) {
            homeScreen();
            System.out.print("Enter your choice (1-5): ");
            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        checkBalance();
                        break;
                    case 2:
                        depositFunds();
                        break;
                    case 3:
                        withdrawFunds();
                        break;
                    case 4:
                        displayCustomerDetails();
                        break;
                    case 5:
                        System.out.println("Thank you for using HDFC ATM");
                        scanner.close();
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Please enter a number 1 to 5.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input");
                scanner.next();
            }
        }
    }


    private static void customerDetails() {
        System.out.println("-----Welcome to HDFC ATM-----");

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your account number: ");
        String accNo = scanner.nextLine();

        System.out.println("Enter your IFSC code: ");

        String ifsc = scanner.nextLine();

        System.out.println("Enter your initial balance: ");
        double balance = scanner.nextDouble();

        currentCustomer = new BankAccount(name, accNo, ifsc, balance);
        System.out.println("Customer details saved successfully");

    }

    private static void homeScreen() {
        System.out.println("-----HDFC ATM-----");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Customer Details");
        System.out.println("5. Exit");

    }


    private static void checkBalance() {
        scanner.nextLine();
        System.out.println("Enter your name: ");
        String enteredName = scanner.nextLine();

        System.out.println("Enter your account number: ");
        String enteredAccNo = scanner.nextLine();

        if (currentCustomer.validatecurrentCustomer(enteredName, enteredAccNo)) {
            System.out.println("Current Balance: Rs. " + currentCustomer.getBalance());
        } else {
            System.out.println("Customer verification failed");
        }
    }


    private static void depositFunds() {
        scanner.nextLine();
        System.out.println("Enter your name: ");
        String enteredName = scanner.nextLine();

        System.out.println("Enter your account number: ");
        String enteredAccNo = scanner.nextLine();
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        try {
            currentCustomer.deposit(amount);
            System.out.println("Amount deposited successfully");
        } catch (Exception e) {
            System.out.println("Deposit failed: " + e.getMessage());
        }
    }


    private static void withdrawFunds() {
        scanner.nextLine();
        System.out.println("Enter your name: ");
        String enteredName = scanner.nextLine();

        System.out.println("Enter your account number: ");
        String enteredAccNo = scanner.nextLine();

        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();

        System.out.print("Enter PIN: ");
        int pin = scanner.nextInt();
        scanner.nextLine();

        if (!currentCustomer.validatePin(pin)) {
            System.out.println("Invalid PIN");
            return;
        }
        if (!currentCustomer.validatecurrentCustomer(enteredName, String.valueOf(enteredAccNo))) {
            System.out.println("Customer verification failed");
            return;
        }
        try {
            currentCustomer.withdraw(amount);
            System.out.println("Cash withdrawal successfully");
        } catch (Exception e) {
            System.out.println("Withdrawal failed: " + e.getMessage());
        }
    }


    private static void displayCustomerDetails() {
        System.out.println(currentCustomer + "\n");
    }
}


