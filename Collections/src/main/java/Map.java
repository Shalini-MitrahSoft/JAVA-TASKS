//public class Map {
//    public static void main(String[] args) {
//        Map<String, Integer > m = new HashMap<String, Integer>();
//        m.put("s", 1);
//        m.put("s", 2);
//        System.out.println(m);
//
//
//    }
//
//}
//import java.util.Scanner;
//import java.util.Stack;
//
//public class Bracket {
//    static boolean result(String s) {
//        Stack<Character> st = new Stack<>();
//        for (int i = 0; i < s.length(); i++) {
//            char c = s.charAt(i);
//            if (c == '(' || c == '{' || c == '[') {
//                st.push(c);
//            } else {
//                if (st.isEmpty())
//                    return false;
//                char top = st.pop();
//                if ((c == ')' && top != '(') || (c == '}' && top != '{') || (c == ']' && top != '[')) {
//                    return false;
//                }
//            }
//        }
//        return st.isEmpty();
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String s;
//
//        while (true) {
//            System.out.print("Enter bracket string (only (), {}, [] allowed): ");
//            s = sc.nextLine();
//
//            // Check if the string contains only bracket characters
//            if (s.matches("[(){}\\[\\]]*")) {
//                break; // Exit the loop if the input is valid
//            } else {
//                System.out.println("Invalid input. Please use only bracket characters.");
//            }
//        }
//
//        System.out.println("Result: " + result(s));
//        sc.close();
//    }
//}
