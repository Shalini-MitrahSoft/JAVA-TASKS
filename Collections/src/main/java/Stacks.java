import java.util.Stack;

public class Stacks {
    public static void main(String[] args){
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(3);
        s.push(null);
        s.push("sg");
        System.out.println(s);
        System.out.println(s.pop());
        System.out.println(s);
        System.out.println(s.peek());
        System.out.println(s);
        System.out.println(s.peek());
        System.out.println(s);
    }
}
