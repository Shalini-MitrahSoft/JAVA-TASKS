//public class {
//
//    //Object Creation
//    String name = "shalini";
//    int x=5;
//    public static void main(String[] args){
//        //single object
//
//        Example e= new Example();
//        System.out.println(e.x);
//
//        //Multiple object
//
//        Example E1 = new Example();
//        Example E2 = new Example();
//        System.out.println(E1.x);
//        System.out.println(E2.x);
//    }
//}
//class Example{
//    Example(){
//        System.out.println("Parent constructor");
//    }
//}
//class child extends Example{
//    Child(){
//        System.out.println("Child Constructor");
//    }
//}
//public static void main(String[] args){
//
//}

//super()
//class Parent {
//    Parent() {
//        System.out.println("Parent constructor");
//    }
//}
//class Child extends Parent {
//    Child() {
//        super();
//        System.out.println("Child constructor");
//    }
//
//    public static void main(String[] args){
//        Child c = new Child();
//    }
//}

//this()
class Demo{
    Demo(){
        this(10);
        System.out.println("no arg constructor");
    }
    Demo(int a ){
        System.out.println("Parameterized constructor");
    }
    public static void main(String[] args) {
        Demo d = new Demo();
    }

}
