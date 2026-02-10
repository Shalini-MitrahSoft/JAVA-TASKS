package org.example;

public class AutoUnauto {
    public static void main(String[] args){
        int c=10;
        Integer b=c;
        System.out.println(b);

        Integer x=Integer.valueOf(120);
        int y=x;
        System.out.println(y);

        Integer f=128;
        Integer d=128;
        Integer g= Integer.valueOf(100);
        System.out.println(f==d);
        System.out.println(f==g);


        System.out.println(f.equals(d));
        System.out.println(f.equals(g));
    }
}
