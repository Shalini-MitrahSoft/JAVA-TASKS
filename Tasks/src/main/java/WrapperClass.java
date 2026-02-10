public class WrapperClass {
    public static void main(String[] args){
       int a=80;
       Integer b=a;
       System.out.println("The int is: " + a);
       System.out.println("The Integer is: " + b);
       int backtoInt = b;
       System.out.println("The back to int is: " + backtoInt);
    }
}
