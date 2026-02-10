abstract class TV{
    abstract void turnOn();
    abstract void turnOff();
}
class Remote extends TV{

    @Override
    void turnOn(){
        System.out.println("Tv is on");
    }

    @Override
    void turnOff(){
        System.out.println("Tv is off");
    }
}

public class Abstraction {
    public static void main(String[] args){
        TV remote = new Remote();
        remote.turnOn();
        remote.turnOff();
    }
}
