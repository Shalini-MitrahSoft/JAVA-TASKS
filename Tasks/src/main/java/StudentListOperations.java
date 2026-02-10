import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentListOperations {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> classA = new ArrayList<>();
        List<String> classB = new ArrayList<>();

        System.out.println("--- Enter names for Class A (5 students) ---");
        getInput(scanner, classA, 5);
        System.out.println("--- Enter names for Class B (5 students) ---");
        getInput(scanner, classB, 5);
        scanner.close();

        System.out.println("\nClass A: " + classA);
        System.out.println("Class B: " + classB);
        System.out.println("------------------------------------------\n");

        // 1. Union: Create a new list with all elements from A and B
        List<String> unionList = new ArrayList<>(classA);
        unionList.addAll(classB);
        System.out.println("1. Union (Class A + Class B):");
        printResult(unionList);

        // 2. Intersection: Create a new list with only common elements
        List<String> intersectionList = new ArrayList<>(classA);
        intersectionList.retainAll(classB);
        System.out.println("2. Intersection (Common values):");
        printResult(intersectionList);

        // 3. Difference: Create a new list with elements in A that are not in B
        List<String> differenceList = new ArrayList<>(classA);
        differenceList.removeAll(classB);
        System.out.println("3. Difference (Values in A not in B):");
        printResult(differenceList);

        // 4. Subset Check: Check if all elements of B are in A
        boolean isSubset = classA.containsAll(classB);
        System.out.println("4. Subset Check (Are all Class B values in Class A?):");
        if (isSubset) {
            System.out.println("Result: Yes, Class B is a subset of Class A.");
        } else {
            System.out.println("Result: No, some values of Class B are not available in Class A.");
        }
    }

    /**
     * Helper method to get student names from the user.
     */
    private static void getInput(Scanner scanner, List<String> list, int count) {
        for (int i = 0; i < count; i++) {
            System.out.print("Enter student name " + (i + 1) + ": ");
            list.add(scanner.nextLine());
        }
    }

    /**
     * Helper method to print the result list, or a message if it is empty.
     */
    private static void printResult(List<String> list) {
        if (list.isEmpty()) {
            System.out.println("Result: Value is not available");
        } else {
            System.out.println("Result: " + list);
        }
    }
}
