import java.util.Arrays;

public class DescendingArray{
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 7, 1};
        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Array sorted in descending order: " + Arrays.toString(arr));
    }
}
