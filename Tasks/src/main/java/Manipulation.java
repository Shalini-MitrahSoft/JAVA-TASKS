
import java.util.Scanner;

public class Manipulation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Sentence:");
        String sentence = sc.nextLine();
        String insert;

        while (true) {
            System.out.println("Enter a Word to insert:");
            insert = sc.nextLine().trim();
            if (insert.contains(" ")) {
                System.out.println("Error: Enter only one word.");
            } else {
                break;
            }
        }

        System.out.println("Enter a Word Position:");
        int position = Integer.parseInt(sc.nextLine());

        String[] words = sentence.split("\\s+");
        int numWords = words.length;

        if (position >= 1 && position < numWords + 1) {
            String result = "";
            for (int i = 0; i < numWords; i++) {
                if (i == position - 1) {
                    result += insert + " ";
                }
                result += words[i] + " ";
            }
            if (position == numWords + 1) {
                result += insert;
            }
            result = result.trim();
            System.out.println("New sentence: " + result);
        } else {
            System.out.println("Error: Enter a valid position");
        }

        sc.close();
    }
}
