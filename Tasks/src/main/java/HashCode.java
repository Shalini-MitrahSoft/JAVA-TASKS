//public class HashCode {
//    int id = 101;
//
//    @Override
//    public int hashCode(){
//        return id*31;
//    }
//    public static void main(String[] args){
//        HashCode hc = new HashCode();
//        System.out.println(hc.hashCode());
//    }
//}
import java.util.Objects;

class Person {
    String name;
    int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Person other = (Person) obj;
        return age == other.age && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static void main(String[] args) {
        Person person1 = new Person("Rahul", 25);
        Person person2 = new Person("Rahul", 25);
        Person person3 = new Person("Rinki", 30);
        System.out.println(person1.toString());
        System.out.println(person3);
        System.out.println(person1.equals(person2));
        System.out.println(person1.equals(person3));
        System.out.println(person1.hashCode());
        System.out.println(person2.hashCode());
        System.out.println(person3.hashCode());



    }
}
