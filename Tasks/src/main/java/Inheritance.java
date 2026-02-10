class Ass{
    Ass(){

        System.out.println("class A");
    }
}
class Bss extends Ass{
    Bss(){
        System.out.println("class B");
    }
}
class Css extends Bss {
    Css(){
        System.out.println("class C");
    }
}
public class Inheritance {
    public static void main(String[] args){
        Css c = new Css();

    }
}
