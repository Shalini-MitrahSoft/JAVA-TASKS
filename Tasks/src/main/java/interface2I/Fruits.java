package interface2I;

class Fruits implements Apple, Banana {
    public void myMethod() {
        System.out.println("A for Apple");
    }

    public void method() {
        System.out.println("B for banana");
    }
}
