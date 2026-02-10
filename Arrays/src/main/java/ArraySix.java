public class ArraySix {
    public static void main(String[] args) {
        int[] arr = {4, 2, 8, 4, 9, 2, 4, 1, 8};
        int[] unique = new int[arr.length];
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean duplicate = false;
            for (int j = 0; j < count; j++) {
                if (arr[i] == unique[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                unique[count] = arr[i];
                count++;
            }
        }
        int[] finalArray = new int[count];
        for (int k = 0; k < count; k++) {
            finalArray[k] = unique[k];
        }
        System.out.print("Array without duplicates: ");
        for (int num : finalArray) {
            System.out.print(num + " ");
        }
    }
}
