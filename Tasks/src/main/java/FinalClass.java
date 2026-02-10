//// class Parent {
////    final void display(){
////        System.out.println("Final class");
////    }
////}
//// class FinalClass extends Parent {
////    @Override
////    void display(){
////        System.out.println("new child class");
////    }
////    public static void main(String[] args){
////        FinalClass fc = new FinalClass();
////        fc.display();
//////        fc.show();
////    }
////
////}
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Scanner;
//
//public class WordInsert {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        // 1. Get original string
//        System.out.println("Enter original sentence:");
//        String original = sc.nextLine();
//
//        // 2. Get word to add
//        System.out.println("Enter word to add:");
//        String wordToAdd = sc.next();
//
//        // 3. Get word position (1-based)
//        System.out.println("Enter word position (e.g., 1 for start):");
//        int pos = sc.nextInt();
//
//        // Split original string into a list of words
//        List<String> words = new ArrayList<>(Arrays.asList(original.split(" ")));
//
//        // 4. Add new word at the specified position (adjusting for 0-indexing)
//        // Position 1 becomes index 0
//        if (pos > 0 && pos <= words.size() + 1) {
//            words.add(pos - 1, wordToAdd);
//        } else {
//            System.out.println("Invalid position. Adding to the end.");
//            words.add(wordToAdd);
//        }
//
//        // 5. Join words back into a single string
//        String result = String.join(" ", words);
//        System.out.println("Updated Sentence: " + result);
//
//        sc.close();
//    }
//}
