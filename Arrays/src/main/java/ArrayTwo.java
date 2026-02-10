public class ArrayTwo {
    public static double calculateAverage(int[] arr) {
        double sum = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }
        if (n == 0) {
            return 0;
        }
        return sum / n;
    }

    public static void main(String[] args) {
        int[] data = {1, 2, 3, 4, 5};
        double avg = calculateAverage(data);
        System.out.println("The average is: " + avg);
    }
}
