import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String original = scanner.nextLine();

        String reversed = "";
        int length = original.length();
        for (int i = length - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }
        if (original.equalsIgnoreCase(reversed)) {
            System.out.println(original + "' is a palindrome.");
        } else {
            System.out.println( original + "' is not a palindrome.");
        }
        scanner.close();
    }
}
