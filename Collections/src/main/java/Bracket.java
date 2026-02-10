import java.util.Scanner;
import java.util.Stack;

public class Bracket {
    static boolean result(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            } else {
                if (st.isEmpty())
                    return false;
                char top = st.pop();
                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s;
        while (true) {
            System.out.print("Enter bracket string: ");
            s = sc.nextLine();

            if (s.matches("[(){}\\[\\]]*")) {

                System.out.println("Result: " + result(s));
            } else {

                System.out.println("Invalid input. Enter only bracket characters.");
            }
        }
    }
}
