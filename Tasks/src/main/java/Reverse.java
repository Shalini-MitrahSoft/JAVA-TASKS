public class Reverse {
    public static void main(String[] args){
        String rev = "Java";
        StringBuilder sb = new StringBuilder();
        for(int i= rev.length() -1; i >=0; i--){
          sb.append(rev.charAt(i));
        }
        String reversed = sb.toString();
        System.out.println(reversed);

    }
}
