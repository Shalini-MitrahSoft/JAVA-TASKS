//public class Variables {
//    public static void main(String[] args){
//          int a =10;
//          double d = a;
//        System.out.println(a);
//        System.out.println(d);
//
//        double b = 10.89d;
//        int c = (int) b;
//        System.out.println(b);
//        System.out.println(c);
//
//        int f = 600;
//        long l = f;
//        System.out.println(f);
//        System.out.println(l);
//
//       int g=65;
//       char j = (char) g;
//        System.out.println(g);
//        System.out.println(j);
//
//
//    }

//class F{
//    int a =10;
//}
//class G extends F{
//    int a=20;
//}
//class Variables {
//    public static void main(String[] args) {
//         F f = new G();//upcasting
//
//        System.out.println(f.a);
//        G g = (G) f;//downcasting
//        System.out.println(g.a);
//
//
//
//    }
//}

class F{
    int a =10;
}
class G extends F{
    int a=20;
}
class Variables {
    public static void main(String[] args) {
        F f = new F(); // p
        G g = new G(); // c
        f =g ; // up
        g = (G)f; // down
        System.out.println(f.a);
        System.out.println(g.a);
    }
}