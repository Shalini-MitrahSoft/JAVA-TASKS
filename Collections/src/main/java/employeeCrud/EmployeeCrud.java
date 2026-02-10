package employeeCrud;

import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeCrud {
        public static void main(String[] args) {
            ArrayList<Employees> list = new ArrayList<>();
            Scanner sc = new Scanner(System.in);

            int choice;
            do {
                System.out.println("1. Add");
                System.out.println("2. View");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exist (Min 5 employees is mandatory");
                System.out.println("Choice: ");

                choice = sc.nextInt();

                if (choice == 1) {
                    System.out.println("Enter Id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.println("Enter Salary: ");
                    double salary = sc.nextDouble();

                    list.add(new Employees(id, name, salary));
                    System.out.println("Employee Added Successfully");

                }
                else if (choice == 2) {
                    for (Employees e : list) {
                        System.out.println(e.id + " " + e.name + " " + e.salary);

                    }
                }
                else if (choice == 3) {
                    System.out.println("Enter Id to Update: ");
                    int id = sc.nextInt();

                    for (Employees e : list) {
                        if (e.id == id) {
                            sc.nextLine();
                            System.out.println("New Name: ");
                            e.name = sc.nextLine();

                            System.out.println("New Salary: ");
                            e.salary = sc.nextDouble();

                            System.out.println("Updated the Employee details successfully");
                            break;
                        }
                    }
                }
               else if (choice == 4) {
                    System.out.println("Enter Id to delete: ");
                    int id = sc.nextInt();

                    for (int i = 0; i < list.size(); i++) {
                        if (list.get(i).id == id) {
                            list.remove(i);
                            System.out.println("Deleted the employee details successfully");
                            break;
                        }
                    }

                }
                else if (choice == 5) {
                    if (list.size() < 5) {
                        System.out.println("Must add atleast 5 employees details");
                        choice = 0;
                    } else {
                        System.out.println("Program Ended");
                    }
                } else {
                    System.out.println("Invalid, Enter the choice 1 to 5");
                }


            } while (choice != 5);

        }

    }
