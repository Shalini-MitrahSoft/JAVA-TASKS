//public class example {
//
//    public static void main(String[] args){
//        byte b = (byte)127;
//        System.out.println(b);
//    }
//}
////    private static void printResult(List<String> list) {
////
////        if (list.isEmpty()) {
////            System.out.println("Value is not available");
////        } else {
////
////            for (String name : list) {
////                System.out.println(name);
////            }
////        }
////import java.util.ArrayList;
////import java.util.List;
////import java.util.Scanner;
////
////public class StudentName {
////
////    public static void studentNames(Scanner scanner, List<String> studentList, int count) {
////        for (int i = 0; i < count; i++) {
////            System.out.print("Name " + (i + 1) + ": ");
////            studentList.add(scanner.nextLine());
////        }
////    }
////
////    public static void main(String[] args) {
////        Scanner sc = new Scanner(System.in);
////        List<String> classA = new ArrayList<>();
////        List<String> classB = new ArrayList<>();
////
////        System.out.print("Enter the number of students for Class A: ");
////        int countA = Integer.parseInt(sc.nextLine());
////        studentNames(sc, classA, countA);
////
////        System.out.print("Enter the number of students for Class B: ");
////        int countB = Integer.parseInt(sc.nextLine());
////        studentNames(sc, classB, countB);
////
////
////        List<String> unionList = new ArrayList<>(classA);
////        unionList.addAll(classB);
////        System.out.println("Union of two classes is: " + unionList);
////
////
////        List<String> intersection = new ArrayList<>(classA);
////        intersection.retainAll(classB);
////        System.out.println("Intersection of two classes is: " + intersection);
////
////
////        List<String> symDifference = new ArrayList<>(unionList);
////        symDifference.removeAll(intersection);
////        System.out.println("Difference of two classes is : " + symDifference);
////
////
////
////
////        boolean subSet = classA.containsAll(classB);
////        System.out.println(subSet);
////
////        sc.close();
////    }
////}
//
//
////        if (!classA.isEmpty() && !classB.isEmpty()) {
////            List<String> diffA = new ArrayList<>(classA);
////            diffA.removeAll(classB);
////
////            List<String> diffB = new ArrayList<>(classB);
////            diffB.removeAll(classA);
////            diffA.addAll(diffB);
////
////            System.out.println("Difference of two classes is: " + diffA);
////        } else {
////            System.out.println("value is empty");
////        }
////
//
////
////        if(classA.size() > 0 && classB.size() > 0){
////            List<String> diffA = new ArrayList<>(classA);
////            diffA.removeAll(classB);
////
////            List<String> diffB = new ArrayList<>(classB);
////            diffB.removeAll(classA);
////            diffA.addAll(diffB);
////            System.out.println("Difference of two classes is: " +diffA);
////        }else{
////            System.out.println("Cannot find difference");
////        }
//
////        difference.removeAll(classB);
//
////        System.out.println("Difference of two classes is : " + difference);
//
//
////        for (int i = 0; i < classA.size(); i++) {
////            if (!classB.contains(classA.get(i))) {
////                difference.add(classA.get(i));
////            }
////        }
////
////
////        for (int i = 0; i < classB.size(); i++) {
////            if (!classA.contains(classB.get(i))) {
////                difference.add(classB.get(i));
////            }
////        }
//import java.util.Scanner;
//import java.util.Stack;
//
//public class BalancedBrackets {
//
//    static boolean isBalanced(String s) {
//
//        Stack<Character> st = new Stack<>();
//
//        for (int i = 0; i < s.length(); i++) {
//
//            char c = s.charAt(i);
//
//            if (c == '(' || c == '{' || c == '[') {
//                st.push(c);
//            } else {
//                if (st.isEmpty()) return false;
//
//                char top = st.pop();
//
//                if ((c == ')' && top != '(') ||
//                        (c == '}' && top != '{') ||
//                        (c == ']' && top != '[')) {
//                    return false;
//                }
//            }
//        }
//        return st.isEmpty();
//    }
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter bracket string: ");
//        String s = sc.nextLine();
//
//        System.out.println(isBalanced(s));
//
//        sc.close();
//    }
//}
public class Example {
    public static void main(String[] args) {
        System.out.println("Number of arguments: " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument " + i + ": " + args[i]);
        }
    }
}
