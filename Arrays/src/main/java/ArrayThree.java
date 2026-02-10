public class ArrayThree {
    public static void main(String[] args) {
            int[] arr = {2, 5, 8, 10, 3, 7, 4};
            int count = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] % 2 == 0) {
                    count++;
                }
            }
            System.out.println("The number of even numbers in the array is: " + count);
        }
    }


