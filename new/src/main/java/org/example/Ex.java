package org.example;//import java.util.Scanner;
//
//public class org.example.Ex {
//
//    private static Scanner scanner = new Scanner(System.in);
//    private static BankAccount currentCustomer;
//
//    public static void main(String[] args) {
//
//        initializeCustomerDetails();
//
//        while (true) {
//            displayHomeScreen();
//            System.out.print("Enter your choice (1-5): ");
//
//            try {
//                int choice = scanner.nextInt();
//
//                switch (choice) {
//                    case 1:
//                        checkBalanceWithValidation();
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
//                        System.out.println("Thank you for using HDFC ATM");
//                        scanner.close();
//                        System.exit(0);
//                        break;
//                    default:
//                        System.out.println("Please enter a number between 1 to 5.");
//                }
//            } catch (Exception e) {
//                System.out.println("Invalid input. Try again.");
//                scanner.next();
//            }
//        }
//    }
//
//
//
//    private static void initializeCustomerDetails() {
//        System.out.println("====== Welcome to HDFC ATM ======");
//        System.out.print("Enter your name: ");
//        scanner.nextLine();
//        String name = scanner.nextLine();
//
//        System.out.print("Enter your account number: ");
//        long accNo = scanner.nextLong();
//
//        System.out.print("Enter your IFSC code: ");
//        scanner.nextLine();
//        String ifsc = scanner.nextLine();
//
//        System.out.print("Enter your initial balance: ");
//        double balance = scanner.nextDouble();
//
//        currentCustomer = new BankAccount(name, accNo, ifsc, balance);
//        System.out.println("Customer details saved successfully\n");
//    }
//
//
//
//    private static void displayHomeScreen() {
//        System.out.println("\n========= HDFC ATM =========");
//        System.out.println("1. Check Balance");
//        System.out.println("2. Deposit");
//        System.out.println("3. Withdraw");
//        System.out.println("4. Customer Details");
//        System.out.println("5. Exit");
//        System.out.println("============================");
//    }
//
//
//    private static void checkBalanceWithValidation() {
//
//        scanner.nextLine(); // clear buffer
//
//        System.out.print("Enter your name: ");
//        String enteredName = scanner.nextLine();
//
//        System.out.print("Enter your account number: ");
//        long enteredAccNo = scanner.nextLong();
//
//        if (currentCustomer.validateCustomer(enteredName, enteredAccNo)) {
//            System.out.println("Current Balance: Rs. " + currentCustomer.getBalance());
//        } else {
//            System.out.println("Customer verification failed. Cannot display balance.");
//        }
//    }
//
//
//    private static void depositFunds() {
//        System.out.print("Enter amount to deposit: ");
//        double amount = scanner.nextDouble();
//
//        try {
//            currentCustomer.deposit(amount);
//            System.out.println("Amount deposited successfully");
//        } catch (Exception e) {
//            System.out.println("Deposit failed: " + e.getMessage());
//        }
//    }
//
//
//
//    private static void withdrawFunds() {
//        System.out.print("Enter amount to withdraw: ");
//        double amount = scanner.nextDouble();
//
//        System.out.print("Enter PIN: ");
//        int pin = scanner.nextInt();
//        scanner.nextLine();
//
//        if (!currentCustomer.validatePin(pin)) {
//            System.out.println("Invalid PIN");
//            return;
//        }
//
//        System.out.print("Re-enter your name: ");
//        String name = scanner.nextLine();
//
//        System.out.print("Re-enter your account number: ");
//        long accNo = scanner.nextLong();
//
//        if (!currentCustomer.validateCustomer(name, accNo)) {
//            System.out.println("Customer verification failed");
//            return;
//        }
//
//        try {
//            currentCustomer.withdraw(amount);
//            System.out.println("Cash withdrawal successful");
//        } catch (Exception e) {
//            System.out.println("Withdrawal failed: " + e.getMessage());
//        }
//    }
//
//
//    private static void displayCustomerDetails() {
//        System.out.println("\n" + currentCustomer);
//    }
//}
//
//
//
//class BankAccount {
//
//    private String name;
//    private long accountNumber;
//    private String ifscCode;
//    private double balance;
//
//    private final int PIN = 8784;
//    private final double TRANSACTION_LIMIT = 20000.0;
//    private final double MIN_DEPOSIT = 1000.0;
//
//    public BankAccount(String name, long accountNumber, String ifscCode, double balance) {
//        this.name = name;
//        this.accountNumber = accountNumber;
//        this.ifscCode = ifscCode;
//        this.balance = balance;
//    }
//
//    public double getBalance() {
//        return balance;
//    }
//
//    public void deposit(double amount) throws Exception {
//        if (amount < MIN_DEPOSIT)
//            throw new Exception("Minimum deposit is Rs. " + MIN_DEPOSIT);
//        if (amount > TRANSACTION_LIMIT)
//            throw new Exception("Deposit limit exceeded");
//        balance += amount;
//    }
//
//    public void withdraw(double amount) throws Exception {
//        if (amount > TRANSACTION_LIMIT)
//            throw new Exception("Transaction limit exceeded");
//        if (amount > balance)
//            throw new InsufficientFundsException("Insufficient balance");
//        balance -= amount;
//    }
//
//    public boolean validatePin(int enteredPin) {
//        return PIN == enteredPin;
//    }
//
//    public boolean validateCustomer(String enteredName, long enteredAccNo) {
//        return name.equalsIgnoreCase(enteredName) && accountNumber == enteredAccNo;
//    }
//
//    @Override
//    public String toString() {
//        return "Customer Name : " + name +
//                "\nAccount Number : " + accountNumber +
//                "\nIFSC Code : " + ifscCode +
//                "\nBalance : Rs. " + balance;
//    }
//}
//
//
//class InsufficientFundsException extends Exception {
//    public InsufficientFundsException(String message) {
//        super(message);
//    }
//}



//------------------------------
        import java.util.Scanner;

public class Ex {

    static Scanner sc = new Scanner(System.in);


    static String name;
    static long accountNo;
    static String ifsc;
    static double balance;

    static final int PIN = 8784;
    static final double MIN_DEPOSIT = 1000;
    static final double LIMIT = 20000;

    public static void main(String[] args) {


        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        accountNo = sc.nextLong();

        System.out.print("Enter IFSC Code: ");
        sc.nextLine();
        ifsc = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();

        while (true) {
            System.out.println("\n----- HDFC ATM -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Customer Details");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    showDetails();
                    break;
                case 5:
                    System.out.println("Thank you for using ATM");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }


    static void checkBalance() {
        sc.nextLine();

        System.out.print("Enter Name: ");
        String ename = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long eacc = sc.nextLong();

        if (ename.equalsIgnoreCase(name) && eacc == accountNo) {
            System.out.println("Balance: Rs. " + balance);
        } else {
            System.out.println("Customer validation failed");
        }
    }


    static void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amt = sc.nextDouble();

        if (amt < MIN_DEPOSIT) {
            System.out.println("Minimum deposit is Rs. " + MIN_DEPOSIT);
        } else if (amt > LIMIT) {
            System.out.println("Deposit limit exceeded");
        } else {
            balance += amt;
            System.out.println("Deposit successful");
        }
    }


    static void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amt = sc.nextDouble();

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        sc.nextLine();
        System.out.print("Enter Name: ");
        String ename = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long eacc = sc.nextLong();

        if (enteredPin != PIN) {
            System.out.println("Invalid PIN");
        } else if (!ename.equalsIgnoreCase(name) || eacc != accountNo) {
            System.out.println("Customer validation failed");
        } else if (amt > LIMIT) {
            System.out.println("Transaction limit exceeded");
        } else if (amt > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amt;
            System.out.println("Withdrawal successful");
        }
    }


    static void showDetails() {
        System.out.println("\nName: " + name);
        System.out.println("Account Number: " + accountNo);
        System.out.println("IFSC Code: " + ifsc);
        System.out.println("Balance: Rs. " + balance);
    }
}