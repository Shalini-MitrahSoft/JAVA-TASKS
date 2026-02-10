package atm;

import java.util.Objects;

class BankAccount implements Bank {
    private String name;
    private String accountNumber;
    private String ifscCode;
    private double balance;

    private final double limit = 20000.0;
    private final double minDeposit = 1000.0;

    public BankAccount(String name, String accountNumber, String ifscCode, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.balance = balance;
    }

    public static boolean isValidIfscCode(String ifsc) {
        return ifsc != null && ifsc.matches("^[A-Z]{4}0[A-Z0-9]{6}$");
    }

    public static boolean isValidAccountNumber(String accNo) {
        return accNo != null && accNo.matches("^\\d{9,18}$");
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public void deposit(double amount) throws Exception {
        if (amount < minDeposit) {
            throw new InsufficientDepositException("Minimum deposit is Rs. " + minDeposit);
        }
        if (amount > limit) {
            throw new Exception("Deposit limit exceeded: Rs. " + limit);
        }
        balance += amount;
    }

    @Override
    public void withdraw(double amount) throws Exception {
        if (amount > balance){
            throw new InsufficientFundsException("Insufficient balance");
        }
        if (amount <= 0) {
            throw new Exception("Amount must be positive");
        }
        balance -= amount;
    }

    @Override
    public boolean validateCurrentCustomer(String enteredName, String enteredAccNo) {
        return Objects.equals(this.name, enteredName) && Objects.equals(this.accountNumber, enteredAccNo);
    }

    @Override
    public String toString() {
        return "Customer Name : " + name + "\nAccount Number : " + accountNumber + "\nIFSC Code : " + ifscCode + "\nBalance : Rs. " + balance;
    }
}
