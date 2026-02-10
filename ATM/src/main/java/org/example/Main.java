////package atm;
////import java.util.Scanner;
////
////public class Customer {
////    static class BankAccount {
////        private String accountHolderName;
////        private String accountNumber;
////        private String ifscCode;
////        private double balance;
////
////        public BankAccount(String accountHolderName, String accountNumber, String ifscCode, double balance) {
////            this.accountHolderName = accountHolderName;
////            this.accountNumber = accountNumber;
////            this.ifscCode = ifscCode;
////            this.balance = balance;
////        }
////
////
////        @Override
////        public String toString() {
////            return "Account Details:\n" +
////                    "Holder Name: " + accountHolderName + "\n" +
////                    "Account Number: " + accountNumber + "\n" +
////                    "IFSC Code: " + ifscCode + "\n" +
////                    "Balance: \u20B9" + balance; // Example using Rupee symbol
////        }
////    }
////
////    public static void main(String[] args) {
////
////        Scanner scanner = new Scanner(System.in);
////
////        System.out.println("Enter Account Holder Name:");
////        String name = scanner.nextLine();
////
////        System.out.println("Enter Account Number:");
////        String accNo = scanner.nextLine();
////
////        System.out.println("Enter IFSC Code:");
////        String ifsc = scanner.nextLine();
////
////        System.out.println("Enter Balance:");
////        double bal = scanner.nextDouble();
////
////
////        scanner.close();
////
////
////        BankAccount account = new BankAccount(name, accNo, ifsc, bal);
////
////
////        System.out.println("\nSuccessfully stored account details:");
////        System.out.println(account.toString());
////    }
////}
////
//import java.util.Scanner;
//
//// 1. Custom Exception for Insufficient Funds
//class InsufficientFundsException extends Exception {
//    public InsufficientFundsException(String message) {
//        super(message);
//    }
//}
//
//// 2. Customer Class to manage details and balance
//class Customer {
//    private String name;
//    private long bankAccNo;
//    private String ifscCode;
//    private double balance;
//    // The specified OTP/PIN for validation - kept static as per original logic
//    private final int correctPin = 8784;
//    private final double DAILY_LIMIT = 20000.0;
//    private final double MINIMUM_DEPOSIT = 1000.0;
//
//    public Customer(String name, long bankAccNo, String ifscCode, double initialBalance) {
//        this.name = name;
//        this.bankAccNo = bankAccNo;
//        this.ifscCode = ifscCode;
//        this.balance = initialBalance;
//    }
//
//    public double getBalance() {
//        return balance;
//    }
//
//    public void deposit(double amount) throws Exception {
//        if (amount < MINIMUM_DEPOSIT) {
//            throw new Exception("Minimum deposit amount is Rs " + MINIMUM_DEPOSIT + ".");
//        }
//        if (amount > DAILY_LIMIT) {
//            throw new Exception("Deposit limit exceeded! Maximum daily limit is Rs " + DAILY_LIMIT + ".");
//        }
//        balance += amount;
//    }
//
//    public void withdraw(double amount) throws InsufficientFundsException, Exception {
//        if (amount > balance) {
//            throw new InsufficientFundsException("Insufficient funds!");
//        }
//        if (amount > DAILY_LIMIT) {
//            throw new Exception("Transaction limit exceeded! Maximum daily limit is Rs " + DAILY_LIMIT + ".");
//        }
//        balance -= amount;
//    }
//
//    public boolean validatePin(int enteredPin) {
//        return this.correctPin == enteredPin;
//    }
//
//    @Override
//    public String toString() {
//        return "Customer name : " + name + "\n" +
//                "Bank acc no : " + bankAccNo + "\n" +
//                "IFSC code : " + ifscCode + "\n" +
//                "Balance : " + balance + "Rs";
//    }
//}
//
//// 3. Main ATM Simulation Class
//public class Main {
//    private static Scanner scanner = new Scanner(System.in);
//    // Initialize a single customer instance, initially null until details are taken
//    private static Customer currentCustomer;
//
//    public static void main(String[] args) {
//        // Take customer details using Scanner before entering the main ATM loop
//        initializeCustomerDetails();
//
//        // Main application loop (Constraint 1: always returns to home screen)
//        while (true) {
//            displayHomeScreen();
//            System.out.print("Enter your choice (1-4, or 5 to Exit): ");
//            try {
//                int choice = scanner.nextInt();
//                switch (choice) {
//                    case 1:
//                        checkBalance();
//                        break;
//                    case 2:
//                        depositFunds();
//                        break;
//                    case 3:
//                        withdrawFunds();
//                        break;
//                    case 4:
//                        displayCustomerDetails();
//                        break;
//                    case 5:
//                        System.out.println("Thank you for using HDFC ATM. Goodbye!");
//                        // Close the scanner before exiting the program
//                        scanner.close();
//                        System.exit(0);
//                        break;
//                    default:
//                        System.out.println("\nInvalid choice. Please enter a number between 1 and 5.");
//                }
//            } catch (java.util.InputMismatchException e) {
//                System.out.println("\nInvalid input. Please enter a valid number.");
//                scanner.next(); // Clear the invalid input
//            } catch (Exception e) {
//                // Catch any general exception
//                System.out.println("\nAn unexpected error occurred: " + e.getMessage());
//            }
//            System.out.println("\n==================================================================\n");
//        }
//    }
//
//    private static void initializeCustomerDetails() {
//        System.out.println("--- Welcome to HDFC ATM Setup ---");
//        System.out.print("Enter Customer Name: ");
//        // Consume the newline left by previous nextInt/nextDouble calls if any, then read the name
//        scanner.nextLine();
//        String name = scanner.nextLine();
//
//        System.out.print("Enter Bank Account Number (long): ");
//        long accNo = scanner.nextLong();
//
//        System.out.print("Enter IFSC Code: ");
//        // Consume the newline
//        scanner.nextLine();
//        String ifsc = scanner.nextLine();
//
//        System.out.print("Enter Initial Balance (double): ");
//        double initialBalance = scanner.nextDouble();
//
//        currentCustomer = new Customer(name, accNo, ifsc, initialBalance);
//        System.out.println("\nCustomer details successfully set up. Proceeding to ATM menu.\n");
//    }
//
//    private static void displayHomeScreen() {
//        System.out.println("=====================Welcome to HDFC =============================");
//        System.out.println("HDFC ATM");
//        System.out.println("1. Check balance");
//        System.out.println("2. Deposit");
//        System.out.println("3. Withdraw");
//        System.out.println("4. Customer details (name, bank acc no, IFSC code, balance)");
//        System.out.println("5. Exit");
//        System.out.println("==================================================================");
//    }
//
//    private static void checkBalance() {
//        if (currentCustomer != null) {
//            System.out.println("\nCurrent Balance: Rs " + currentCustomer.getBalance());
//        } else {
//            System.out.println("Error: Customer details not found.");
//        }
//    }
//
//    private static void depositFunds() {
//        if (currentCustomer == null) {
//            System.out.println("Error: Customer details not found.");
//            return;
//        }
//        System.out.print("Enter the amount to deposit (min Rs 1000, max Rs 20000): Rs ");
//        double amount = scanner.nextDouble();
//        try {
//            currentCustomer.deposit(amount);
//            System.out.println("Rs " + amount + " deposited successfully!");
//            System.out.println("Updated Balance: Rs " + currentCustomer.getBalance());
//        } catch (Exception e) {
//            // Custom exception handling for validation constraints (min amount, limits)
//            System.out.println("Deposit failed: " + e.getMessage());
//        }
//    }
//
//    private static void withdrawFunds() {
//        if (currentCustomer == null) {
//            System.out.println("Error: Customer details not found.");
//            return;
//        }
//        System.out.print("Enter the amount to withdraw (max Rs 20000): Rs ");
//        double amount = scanner.nextDouble();
//        // 3. OTP/PIN Validation
//        System.out.print("Enter the pin (ex: 8784): ");
//        int enteredPin = scanner.nextInt();
//        if (currentCustomer.validatePin(enteredPin)) {
//            try {
//                currentCustomer.withdraw(amount);
//                // Simulate processing time
//                System.out.println("\"Remove the card and wait for the cash\" (After 10sec)");
//                // In a real application, you might add Thread.sleep(10000) here for a 10-sec delay.
//                System.out.println("\"Cash withdraw successful!\"");
//                System.out.println("Updated Balance: Rs " + currentCustomer.getBalance());
//            } catch (InsufficientFundsException e) {
//                // Handle the custom exception if balance is low
//                System.out.println("Withdrawal failed: " + e.getMessage());
//            } catch (Exception e) {
//                // Handle daily limits/other constraints
//                System.out.println("Withdrawal failed: " + e.getMessage());
//            }
//        } else {
//            System.out.println("Invalid PIN. Transaction cancelled.");
//        }
//    }
//
//    private static void displayCustomerDetails() {
//        if (currentCustomer != null) {
//            System.out.println("\n" + currentCustomer.toString());
//        } else {
//            System.out.println("Error: Customer details not found.");
//        }
//    }
//}
