import java.util.Arrays;
import java.util.Scanner; // Import the Scanner class

public class ArraySeven {
    public static void main(String[] args) {

        int[] originalArray = {10, 20, 30, 40, 50};
        System.out.println("Original array: " + Arrays.toString(originalArray));
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the index to delete: ");
        int indexToDelete = scanner.nextInt();
        scanner.close();
        int[] newArray = new int[originalArray.length - 1];
        for (int i = 0, j = 0; i < originalArray.length; i++) {
            if (i != indexToDelete) {
                newArray[j] = originalArray[i];
                j++;
            }
        }
        System.out.println("After deleting index: "+ Arrays.toString(newArray));
    }
}
