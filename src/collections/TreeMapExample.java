package collections;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
    static void main(String[] args) {
        Map<Integer, String> map = new TreeMap<>();

        map.put(40, "Santosh");
        map.put(10, "Rahul");
        map.put(30, "Jitesh");
        map.put(20, "Suhas");
      //  map.put(null, "Ravi");
        map.put(10, "Rohit");
map.put(11,null);
        System.out.println("null value allowed but key not");
        System.out.println(map);
    }
}
