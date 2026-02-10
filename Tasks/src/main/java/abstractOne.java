abstract class Dance{
    abstract void step();
    abstract void smile();  //abstract method
    public void tired(){    //normal method
        System.out.println("tired");
    }
}

class Common extends Dance{
    @Override
    public void step(){
        System.out.println("dancing");
    }

    @Override
    public void smile(){
        System.out.println("smiling");
    }
}
public class abstractOne {
    public static void main(String[] args){
        Common c = new Common();
        c.step();
        c.smile();
        c.tired();
    }
}
