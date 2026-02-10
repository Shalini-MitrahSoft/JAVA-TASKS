public class ArrayNine {
    public static void main(String[] args) {

        int[] arr= {12, 15, 60, 120, 180, 200};
        int count = 0;
        for (int number : arr) {
            if (number % 4 == 0 && number % 3 == 0 && number % 5 == 0) {
                count++;
            }
        }
        System.out.println("The array is: " + java.util.Arrays.toString(arr));
        System.out.println("The count of numbers divisible by 4, 3, and 5 is: " + count);
    }
}
