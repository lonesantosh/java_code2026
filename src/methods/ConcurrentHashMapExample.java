package methods;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    static void main(String[] args) {

        Map<Integer, String> map = new ConcurrentHashMap<>();
        map.put(4, "Santosh");
        map.put(1, "Rahul");
        map.put(3, "Jitesh");

        map.put(2, "Suhas");
        map.put(2, "Rohit");
        map.put(5, null);
        // map.put(null,"Ravi");
        System.out.println("null key & value not allowed");
        System.out.println(map);
    }
}
