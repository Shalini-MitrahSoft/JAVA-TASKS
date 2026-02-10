import java.util.*;

public class Maps {
    public static void main(String[] args){
        HashMap<Integer, String> h = new HashMap<>();
        h.put(1, "Hello");
        h.put(2, "welcome");
        h.put(3, "Hello");

        System.out.println(h);
        h.put(2, "to");

        HashMap<Integer, String> cl =(HashMap<Integer, String>) h.clone();
        System.out.println(cl);

        Map<Integer, String > m = new LinkedHashMap<>();
        m.put(1,"hai");
        m.put( null, "java");
        m.put(null, null);
        System.out.println(m);

        TreeMap<Integer,String> t = new TreeMap<>();
        t.put(3, "hai");
        t.put(2, "hello");
        t.put(4, "you");
        t.put(1, "pop");
        t.put(5, null);
        t.put(6, null);
        System.out.println(t);
        t.remove(5);
        System.out.println(t);


        System.out.println(t.containsKey(2));
        System.out.println(t.containsValue("pop"));
        System.out.println(t.containsValue("java"));
        System.out.println(t.containsValue(null));
        System.out.println(t.size());
        System.out.println(t.isEmpty());
        t.clear();
        System.out.println(t);




    }

}
