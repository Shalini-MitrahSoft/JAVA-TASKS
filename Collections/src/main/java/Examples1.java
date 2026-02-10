import java.util.HashMap;
import java.util.Map;

public class Examples1 {
    public static void main(String[] args){
        Map<Integer, Integer> ml = new HashMap<>();
        ml.put(2,39);
        ml.put(4, 80);
        ml.put(4, 90);
        System.out.println(ml);
        System.out.println(ml.get(4));


    }
}
