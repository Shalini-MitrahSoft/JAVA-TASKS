package package1;

public class DefaultTest {
    public static void main(String[] args){
        Default1 d = new Default1();
        System.out.println("variable access: " + d.msg);
        System.out.println("Method access: ");
        d.displayMsg();
    }
}
