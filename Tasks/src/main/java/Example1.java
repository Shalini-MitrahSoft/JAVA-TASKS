//class Student{
//    int id;
//    String name;
//    public Student(int id, String name){
//        this.id = id;
//        this.name = name;
//    }
//
//
//}
//public class Example1 {
//    public static void main(String[] args) {
//        Student s = new Student(1,"Hari");
//        System.out.println(s.id);
//        System.out.println(s.name);
//
//    }
//}

//class Animal{
//    void eat(){
//        System.out.println("eats Food");
//    }
//}
//class Dog extends Animal{
//    void bark(){
//        System.out.println("dog bark");
//    }
//}
//public class Example1{
//    public static void main(String[] args){
//        Dog d =new Dog();
//        d.eat();
//        d.bark();
//    }
//}

class A{
    void check(){
        System.out.println("class a");
    }
}
class B extends A{
    void check(){
        System.out.println("Class b");
    }
}
class C extends A{
    void check(){
        System.out.println("class c");
    }

}
class D extends B{
}
class E extends B{

}
public class Example1{
    public static void main(String[] args){
        D d= new D();
        d.check();
    }
}