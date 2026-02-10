package atmdenominations;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Atm {

    private static int accountBalance = 100000;


    public static Map<Integer, Integer> withdraw(int amount) throws InvalidAmountException, InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidAmountException("Invalid: Amount must be greater than 0");
        }

        if (amount % 100 != 0) {
            throw new InvalidAmountException("Invalid: Amount must be a multiple of 100");
        }

        if (amount > accountBalance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }


        Map<Integer, Integer> denominations = new HashMap<>();
        denominations.put(2000, 0);
        denominations.put(500, 0);
        denominations.put(200, 0);
        denominations.put(100, 0);

        int d = amount;


        for (int note : denominations.keySet()) {
            int count = d / note;
            if (count > 0) {
                denominations.put(note, count);
                d %= note;
            }
        }


        accountBalance -= amount;


        return denominations;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");

        int amount = scanner.nextInt();

        try {

            Map<Integer, Integer> notes = withdraw(amount);


            System.out.println("Dispensed Notes:");
            for (Map.Entry<Integer, Integer> entry : notes.entrySet()) {
                if (entry.getValue() > 0) {
                    System.out.println(entry.getKey() + " -> " + entry.getValue());
                }
            }

            System.out.println("Remaining Balance: ₹" + accountBalance);

        } catch (InvalidAmountException e) {
//            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();

        }catch(InsufficientBalanceException e){
            e.printStackTrace();
        }

        scanner.close();
    }
}
