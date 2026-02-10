public class Static {
    //non-staic
    int k=90;

    //static
    static int b=50;
    public static void main(String[] args){

        //local
        int a=10;
        System.out.println(a);
        System.out.println(b);
        Static s = new Static();

        System.out.println(s.k);




    }
}

