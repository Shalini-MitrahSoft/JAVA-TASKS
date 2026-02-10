package exception;

public class CustomEx {
    public static void voteEligibility(int age ) {
        if (age < 18) {
            throw new HotelUnavailable("Age is not eigible");

        }
        System.out.println(" Age is eligible");
    }
      public static void checkValues(int a ,int b){
          if(a==b){
              throw new OrderNotAvailable("a and b are not equal");
          }
            System.out.println("a and b are equal");
        }

        public static void equal(int a) throws DiscountNotAvailable {
        if(a==0){
            throw new DiscountNotAvailable("a equal to 0");
        }
            System.out.println("a not equal to 0");
        }

    public static void main(String[] args){
//        voteEligibility(16);
//        checkValues(2,2);
//        equal(8);
        try{
            voteEligibility(16);

        }catch (HotelUnavailable e){
//            System.out.println("Exception: " + e);
            e.printStackTrace();
        }


        try{
            checkValues(2,2);

        }catch (OrderNotAvailable e){
//            System.out.println("Exception: " +e);
            e.printStackTrace();
        }


        try{
            equal(0);
        }catch (DiscountNotAvailable e){
//            System.out.println("Exception : " +e);
            e.printStackTrace();
        }
    }
}