package collections;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    static void main(String[] args) {
        Map<Integer, String> mm=new ConcurrentHashMap<Integer, String>();
        // null not allowed
        mm.put(12, "lone");
        mm.put(44, "ravi");
        mm.put(68, "Santosh");
        mm.put(12, "Atish");
        mm.put(33, "Jitesh");
        //mm.put(null, "xyz");
        System.out.println(mm);
    }
}
