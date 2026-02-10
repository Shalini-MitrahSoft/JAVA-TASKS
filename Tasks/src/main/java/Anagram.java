//import java.lang.reflect.Array;
//import java.util.Arrays;
//
//public class Anagram {
//    public static void main(String[] args){
//        String str1 = "listen";
//        String str2 = "silent";
//        char[] arr1 = str1. toCharArray();
//        char[] arr2 = str2.toCharArray();
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//        if(Arrays.equals(arr1,arr2)){
//            System.out.println("Is a Anagram");
//        }else{
//            System.out.println("Not a Anagram");
//        }
//    }
//}
public class Anagram {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        if (isAnagram(str1, str2)) {
            System.out.println("Is an Anagram");
        } else {
            System.out.println("Not an Anagram");
        }
    }

    public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        int[] counts = new int[256];
        for (int i = 0; i < s1.length(); i++) {
            counts[s1.charAt(i)]++;
            counts[s2.charAt(i)]--;
        }
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }
}
