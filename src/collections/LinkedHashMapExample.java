package collections;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    static void main(String[] args) {

        Map<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Santosh");
        map.put(2, "Rahul");
        map.put(3, "Atish");
        map.put(1, "Jitesh");

        map.put(null, "Test");
        map.put(4, null);
        map.put(5,null);

        System.out.println(map);
    }
}
