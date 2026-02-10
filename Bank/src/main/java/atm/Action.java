package atm;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

import static atm.BankAccount.isValidAccountNumber;


class Action {
    private static Scanner scanner = new Scanner(System.in);
    private static BankAccount currentCustomer;

    public static void startAtmSession() {
        customerDetails();
        while (true) {
            homeScreen();
            System.out.print("Enter your choice (1-5): ");
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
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
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private static void customerDetails() {
        System.out.println("-----Welcome to HDFC ATM------");
        String name, accNo, ifsc;
        double balance;
        System.out.print("Enter your name: ");
        name = scanner.nextLine();
        while (true) {
            System.out.print("Enter your account number: ");
            accNo = scanner.nextLine();

            if (isValidAccountNumber(accNo)) {
                break;
            } else {
                System.out.println("Invalid account number format.");
            }
        }
        while (true) {
            System.out.print("Enter your IFSC code: ");
            ifsc = scanner.nextLine().toUpperCase();
            if (BankAccount.isValidIfscCode(ifsc)) {
                break;
            } else {
                System.out.println("Invalid IFSC code format");
            }
        }
        while (true) {
            try {
                System.out.print("Enter your initial balance: ");
                balance = scanner.nextDouble();
                scanner.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("Invalid balance amount");
                scanner.next();
            }
        }
        currentCustomer = new BankAccount(name, accNo, ifsc, balance);
        System.out.println("Customer details saved successfully");
    }

    private static void homeScreen() {
        System.out.println("\n-----HDFC ATM-----");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Display Customer Details");
        System.out.println("5. Exit");
    }

    private static void checkBalance() {
        if (verifyCustomer()) {
            System.out.println("Current Balance: Rs. " + currentCustomer.getBalance());
        }
    }

    private static void depositFunds() {
        if (!verifyCustomer()) return;
        System.out.print("Enter amount to deposit: ");
        double amount = readDoubleInput();
        try {
            currentCustomer.deposit(amount);
            System.out.println("Amount deposited successfully");
//            throw new InsufficientFundsException("Amount deposited successfully");
        } catch (Exception e) {
            System.out.println("Deposit failed");

        }
    }


//
//    private static void withdrawFunds() {
//        if (!verifyCustomer()) {
//            return;
//        }
//
//        System.out.print("Enter amount to withdraw: ");
//        double amount = readDoubleInput();
//
//
//        if (amount < 100) {
//            System.out.println("Minimum withdrawal amount is 100");
//            return;
//        }
//
//        int generatedOtp = ThreadLocalRandom.current().nextInt(1000, 10000);
//        System.out.println("Your OTP is: " + generatedOtp);
//        System.out.print("Enter the OTP to confirm: ");
//        int enteredOtp = readIntInput();
//
//        if (enteredOtp != generatedOtp) {
//            System.out.println("Invalid OTP. Withdrawal cancelled.");
//            return;
//        }
//
//        try {
//            currentCustomer.withdraw(amount);
//            System.out.println("Cash withdrawal successfully");
//
//        } catch (Exception e) {
//            System.out.println("Withdrawal failed: " + e.getMessage());
//        }
//    }
private static void withdrawFunds() {
    if (!verifyCustomer()) {
        return;
    }
    System.out.print("Enter amount to withdraw: ");
    double amount = readDoubleInput();

    if (amount < 100) {
        System.out.println("Minimum withdrawal amount is 100");
        return;
    }
    if (amount % 100 != 0) {
        System.out.println("Please enter an amount in multiples of 100");
        return;
    }


    int generatedOtp = ThreadLocalRandom.current().nextInt(1000, 10000);
    System.out.println("Your OTP is: " + generatedOtp);
    System.out.print("Enter the OTP to confirm: ");
    int enteredOtp = readIntInput();

    if (enteredOtp != generatedOtp) {
        System.out.println("Invalid OTP. Withdrawal cancelled.");
        return;
    }

    try {
        currentCustomer.withdraw(amount);
        System.out.println("Cash withdrawal successfully");
        dispenseDenominations(amount);
    } catch (Exception e) {
        System.out.println("Withdrawal failed: " + e.getMessage());
    }
}


    private static void dispenseDenominations(double amount) {
        System.out.println("Dispensing Cash:");
        int[] denominations = {2000, 500, 200, 100};
        int d = (int) amount;

        for (int denom : denominations) {
            if (d >= denom) {
                int count = d / denom;
                d %= denom;
                System.out.println(denom + " -> " + count);
            }
        }
    }

    private static void displayCustomerDetails() {
        if (currentCustomer == null) {
            System.out.println("Please set up customer details first.");
            return;
        }
        System.out.println(currentCustomer + "\n");
    }

    private static boolean verifyCustomer() {
        System.out.print("Enter your name: ");
        String enteredName = scanner.nextLine();
        System.out.print("Enter your account number: ");
        String enteredAccNo = scanner.nextLine();
        if (currentCustomer.validateCurrentCustomer(enteredName, enteredAccNo)) {
            return true;
        } else {
            System.out.println("Customer verification failed");
            return false;
        }
    }

    private static double readDoubleInput() {
        while (true) {
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a numeric amount: ");
                scanner.next();
            }
        }
    }

    private static int readIntInput() {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input");
                scanner.next();
            }
        }
    }
}

