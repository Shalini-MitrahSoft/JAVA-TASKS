import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class SetName {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
            String input;


            while (true) {
                System.out.println("Enter the String: ");
                input = s.nextLine();

                if (input.isEmpty()) {
                    System.out.println("value is not available. Please try again.");
                } else if (input.matches(".*\\d.*")) {
                    System.out.println("String must not contain numbers. Please try again.");
                } else {


                    input = input.toLowerCase();


                    input = input.replaceAll("\\s", "");

                    Set<String> set = new LinkedHashSet<>();
                    for (int i = 0; i < input.length(); i++) {
                        set.add(String.valueOf(input.charAt(i)));
                    }

                    String result = "";
                    for (String c : set) {
                        result += c;
                    }

                    System.out.println("String :" + result);
                    System.out.println("Number of unique characters: " + set.size());

                }
            }

        }
    }

