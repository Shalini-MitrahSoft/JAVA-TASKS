//public class ExHandling {
//
//
//    public static void main(String[] args) {
//        int n = 10;
//        int m = 0;
//
//        int result = n / m;
//        System.out.println(result);
//    }
//}

//import java.sql.SQLOutput;
//
//        try{
//            int result = n / m;
//            System.out.println(result);
//        }catch (ArithmeticException e){
//            System.out.println("Error: ");
//        }
//    }

//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.IOException;
//
//public class ExHandling {
//    public static void main(String[] args) {
//
//        try {
//            FileReader file = new FileReader("example.txt");
//            BufferedReader fileInput = new BufferedReader(file);
//
//            System.out.println(fileInput.readLine());
//
//            fileInput.close();
//        } catch (IOException e) {
//
//            System.out.println(                                                        e.getMessage());
//        }
//    }
//}



//class Ex{
//    public static void main(String[] args){
//        int a= 10/0;
//        System.out.println(a);
//        System.out.println("tt");
//    }
//}
//

//class Ex{
//    public static void main(String[] args){
//        try{
//            int a = 9;
//            try{
//                int b= 8/0;
//            }catch (Exception e){
//                System.out.println("hai");
//                e.printStackTrace();
//                throw e;
//            }
//        }catch (Exception e){
//            System.out.println("hello");
//            e.printStackTrace();
//        }
//        System.out.println("I will always execute");
//    }
//}

//class Ex {
//    public static void main(String[] args) {
//        try {
//            int a = 9 / 0;
//
//        } catch (ArithmeticException e) {
//            System.out.println("hai");
//            e.printStackTrace();
//            throw e;
//
//        } catch (Exception e) {
//            System.out.println("hello");
//            e.printStackTrace();
//        }
//        System.out.println("I will always execute");
//    }
//}


class UserNotFound extends RuntimeException{
    public UserNotFound(String message){
     super(message);
    }

}

public class ExHandling {
    public static void voteEligibility(int age )  {
        if (age < 18) {
            throw new UserNotFound("Age is not eigible");

        }
            System.out.println("eligible");
    }
    public static void main(String[] args){
//        int vote = 19;
        try{
//            System.out.println(vote);
            voteEligibility(23);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}