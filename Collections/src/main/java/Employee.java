import java.security.PublicKey;
import java.util.ArrayList;

public class Employee {

    String employeeName;
    int  id;
    int salary;
    public Employee(String employeeName, int id, int salary){
        this.employeeName= employeeName;
        this.id= id;
        this.salary= salary;
    }



    @Override
    public String toString() {
        return employeeName + " " + id+ " "+ salary;
    }

    public static void main(String[] args){
        ArrayList l = new ArrayList();
        Employee e1 = new Employee("Shalini", 1, 1000);
        Employee e2 = new Employee("John", 2, 2000);
        Employee e3 = new Employee("Praveen", 3, 3000);
        Employee e4 = new Employee("Hari", 4 ,4000);
        Employee e5 = new Employee("Sri", 5, 5000);

        l.add(e1);
        l.add(e2);
        l.add(e3);
        l.add(e4);
        l.add(e5);
        System.out.println(l);
//        System.out.println(l.get(1).id);
     //update
        Employee newObject1 = new Employee("Dharshini", 1, 35000);
        Employee newObject2 = new Employee("Haresh", 2, 45000);
        Employee newObject3 = new Employee("Vinoth", 1, 555000);
        Employee newObject4 = new Employee("Dhanu", 1, 25000);
        Employee newObject5 = new Employee("Dinesh", 1, 15000);
        l.set(0, newObject1);
        l.set(0, newObject2);
        l.set(2, newObject3);
        l.set(3, newObject4);
        l.set(4, newObject5);

        System.out.println(l);

        //delete
        l.remove(2);
        System.out.println(l);

        l.remove(newObject5);
        System.out.println(l);

        ArrayList cars = new ArrayList();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");

        ArrayList brands = new ArrayList();
        brands.add("Microsoft");
        brands.add("W3Schools");
        brands.add("Apple");

        brands.addAll(cars);

        System.out.println(brands);
        System.out.println(brands.contains("Microsoft"));
//        System.out.println(brand.);
//        System.out.println(brands.containsAll());

    }
}
