import java.util.Arrays;
public class Rotate {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int n = 1;
        System.out.println("Original array: " + Arrays.toString(arr));
        for (int i = 0; i < n; i++) {
            int firstElement = arr[0];
            for (int j = 0; j < arr.length - 1; j++) {
                arr[j] = arr[j + 1];
            }
            arr[arr.length - 1] = firstElement;
        }
        System.out.println("Array after left rotation: " + Arrays.toString(arr));
    }
}

