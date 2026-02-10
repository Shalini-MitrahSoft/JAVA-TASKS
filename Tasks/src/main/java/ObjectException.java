public class ObjectException {
    public static void main(String[] args){
        Exception error = new Exception();
        System.out.println(error);

        try{
         throw error;
        }catch (Exception e){
            System.out.println("no error ");
        }
    }
}
