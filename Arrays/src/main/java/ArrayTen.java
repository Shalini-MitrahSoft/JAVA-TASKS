public class ArrayTen {
    public static void main(String[] args) {
        String[] arr = {"madam", "apple", "racecar", "level", "java"};
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            String str = arr[i];
            boolean isPalindrome = true;
            int len = str.length();
            for (int j = 0; j < len / 2; j++) {
                if (str.charAt(j) != str.charAt(len - 1 - j)) {
                    isPalindrome = false;
                    break;
                }
            }
            if (isPalindrome) {
                total++;
            }
        }

        System.out.println("Total palindromes in array: " + total);
    }
}
