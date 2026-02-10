//
//class InsufficientBalance extends Exception{
//    public InsufficientBalance(String message){
//        super(message);
//    }
//}
//
//public class Banking {
//    public static void check(String name, int balance) throws InsufficientBalance {
//        if(balance <=1000){
//            throw new InsufficientBalance("balance is not available");
//        }else{
//            System.out.println("Balance is available");
//        }
//    }
//    public static void main(String[] args){
//        String name ="John";
//        int balance = 100;
//        try{
//            check(name,balance);
//        }catch (InsufficientBalance e){
//            System.out.println(e.getMessage());
//            e.printStackTrace();
//        }
//    }
//}
import java.util.InputMismatchException;
import java.util.Scanner;
class InsufficientBalance extends Exception {
    public InsufficientBalance(String message) {
        super(message);
    }
}

public class Banking {
    public static void check(String name, int balance) throws InsufficientBalance {
        if (balance <= 1000) {
            throw new InsufficientBalance("Balance is not available");
        } else {
            System.out.println("Balance is available");
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        try {
            System.out.println("Enter account Name: ");
            String name = sc.nextLine();

            System.out.println("Enter account balance: ");
            int balance = sc.nextInt();

            check(name, balance);

        } catch (InsufficientBalance e) {
            e.printStackTrace();

        }
    }
}
