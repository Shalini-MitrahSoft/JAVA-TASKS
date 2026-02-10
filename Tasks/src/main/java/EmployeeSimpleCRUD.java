import java.util.ArrayList;
import java.util.Scanner;

class Em{
    int id;
    String name;
    double salary;

    Em(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeSimpleCRUD {
    public static void main(String[] args) {

        ArrayList<Em> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1 Add");
            System.out.println("2 View");
            System.out.println("3 Update");
            System.out.println("4 Delete");
            System.out.println("5 Exit (Min 5 employees required)");
            System.out.print("Choice: ");

            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Id: ");
                int id = sc.nextInt();

                sc.nextLine();
                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();

                list.add(new Em(id, name, salary));
                System.out.println("Employee Added");

            }
            else if (choice == 2) {
                for (Em e : list) {
                    System.out.println(e.id + " " + e.name + " " + e.salary);
                }
            }
            else if (choice == 3) {
                System.out.print("Enter Id to Update: ");
                int id = sc.nextInt();

                for (Em e : list) {
                    if (e.id == id) {
                        sc.nextLine();
                        System.out.print("New Name: ");
                        e.name = sc.nextLine();

                        System.out.print("New Salary: ");
                        e.salary = sc.nextDouble();

                        System.out.println("Updated");
                        break;
                    }
                }
            }
            else if (choice == 4) {
                System.out.print("Enter Id to Delete: ");
                int id = sc.nextInt();

                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).id == id) {
                        list.remove(i);
                        System.out.println("Deleted");
                        break;
                    }
                }
            }
            else if (choice == 5) {
                if (list.size() < 5) {
                    System.out.println("❌ You must add at least 5 employees before exit!");
                    choice = 0; // force loop to continue
                } else {
                    System.out.println("✅ Program Ended");
                }
            }
            else {
                System.out.println("Invalid Choice! Enter 1 to 5 only.");
            }

        } while (choice != 5);
    }
}
