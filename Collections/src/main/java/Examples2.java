import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class Examples2 {
    public static void main(String[] args) {
        Map<Integer, Integer> k = new ConcurrentHashMap<>() ;
        k.put(1,3);
        k.put(8,7);
        k.put(6,5);
        System.out.println(k);

        Map<Integer, Integer> l = new HashMap<>();
        l.put(1,3);
        l.put(8,7);
        l.put(6,5);
        System.out.println(l);




    }
}
