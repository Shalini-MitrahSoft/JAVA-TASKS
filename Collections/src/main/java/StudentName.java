
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentName {


    public static void studentNames(Scanner scanner, List<String> studentList, int count) {

        for (int i = 0; i < count; i++) {
            System.out.print("Name " + (i + 1) + ": ");
            String name = scanner.nextLine();
            if (name.isEmpty()) {

                System.out.println("value not available");
                return ;
            }
            studentList.add(name);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<String> classA = new ArrayList<>();
        List<String> classB = new ArrayList<>();


        System.out.print("Enter the number of students for Class A: ");
        int countA = Integer.parseInt(sc.nextLine());
        studentNames(sc, classA, countA);


        System.out.print("Enter the number of students for Class B: ");
        int countB = Integer.parseInt(sc.nextLine());
        studentNames(sc, classB, countB);

        List<String> unionList = new ArrayList<>(classA);
        unionList.addAll(classB);
        System.out.println("Union of two classes: " + unionList);


        List<String> intersection = new ArrayList<>(classA);
        intersection.retainAll(classB);
        System.out.println("Intersection of two classes: " + intersection);



        if(countA < countB ) {
            List<String> difference = new ArrayList<>(classB);
            difference .removeAll(classA);
        System.out.println("Difference in two classes is: " +difference);
        }else {
            List<String> difference = new ArrayList<>(classA);
            difference .removeAll(classB);
            System.out.println("difference : "+ difference);

        }


        boolean subset = classA.containsAll(classB);
        System.out.println( subset);

        sc.close();
    }
}
