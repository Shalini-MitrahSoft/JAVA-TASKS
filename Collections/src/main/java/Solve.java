class Generics<T, U>{
    T new1;
    U new2;
    Generics (T new1, U new2){
        this.new1 = new1;
        this.new2 = new2;
    }
    public void print(){
        System.out.println(new1);
        System.out.println(new2);
    }
}
public class Solve{
    public static void main(String[] args) {
        Generics<Integer, String> g = new Generics<>(1, "hello");
        g.print();



    }
    }

