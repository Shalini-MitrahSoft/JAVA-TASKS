class MyClass {
    final int a;

    public MyClass(int a) {
        this.a = a;
    }

    public static void main(String[] args) {
        MyClass f1 = new MyClass(10);
        System.out.println(f1.a);

        MyClass f2 = new MyClass(90);
        System.out.println(f2.a);
    }

}