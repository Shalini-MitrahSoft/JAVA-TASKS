package atm;

import java.util.regex.Pattern;

interface Bank {
    double getBalance();
    void deposit(double amount) throws Exception;
    void withdraw(double amount) throws Exception;
    boolean validateCurrentCustomer(String enteredName, String enteredAccNo);
    String toString();

}
