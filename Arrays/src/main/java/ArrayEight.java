public class ArrayEight {
    public static void main(String[] args) {
        int[] numbers = {12, 345, 6, 7890};
        int totalDigits = 0;
        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];
            if (num < 0) {
                num = -num;
            }
            if (num == 0) {
                totalDigits++;
            } else {
                while (num > 0) {
                    num = num / 10;
                    totalDigits++;
                }
            }
        }
        System.out.println("The total number of digits in the array is: " + totalDigits);
    }
}
