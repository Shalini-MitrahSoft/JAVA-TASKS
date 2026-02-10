package interfaceII;

class Common implements Action {


    @Override
    public void eat() {
        System.out.println("Animal is eating");
    }

    @Override
    public void step() {
        System.out.println("Dance have many Steps");
    }

    @Override
    public void action() {
        System.out.println("Smiling");
    }
}
