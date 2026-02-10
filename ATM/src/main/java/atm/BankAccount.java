package atm;

import java.util.Objects;

class BankAccount {

    private String name;
    private String accountNumber;
    private String ifscCode;
    private double balance;

    private final int pin = 8784;
    private final double limit = 20000.0;
    private final double minDeposit = 1000.0;

    public BankAccount(String name, String accountNumber, String ifscCode, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) throws Exception {
        if (amount < minDeposit)
            throw new Exception("Minimum deposit is 1000");
        if (amount > limit)
            throw new Exception("Deposit limit exceeded");
        balance += amount;
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance)
            throw new InsufficientFundsException("Insufficient balance");
        balance -= amount;
    }

    public boolean validatePin(int enteredPin) {
        return pin == enteredPin;
    }

    public boolean validatecurrentCustomer(String enteredName, String enteredAccNo) {
        return Objects.equals(accountNumber, enteredAccNo);
    }

    @Override
    public String toString() {
        return "Customer Name : " + name +
                "Account Number : " + accountNumber +
                "IFSC Code : " + ifscCode +
                "Balance : Rs. " + balance;
    }
}
