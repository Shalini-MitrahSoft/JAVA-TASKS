import java.util.Scanner;

public class Demo{
    public static void main(String[] args){
        Scanner y= new Scanner(System.in);
        System.out.println("Enter your Year");
        int year= y.nextInt();


        if(((year%4==0) && (year% 100 !=0)) || (year % 400 ==0)){
            System.out.println("Is a Leap Year");
        }else{
            System.out.println("Not a Leap Year");
        }
    }
}