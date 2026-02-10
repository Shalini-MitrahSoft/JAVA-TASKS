class Y{
    public static void add(){
        System.out.println(10+20);
    }
    public static void add(int a)
    {
        System.out.println(a+a);
    }
    public static void add(int a, int b){
        System.out.println(a+b);
    }
}


public class MethodOverloading {
    public static void main(String[] args){
      Y.add(10,20);
    }


}
