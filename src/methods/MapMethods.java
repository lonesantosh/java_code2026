package methods;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapMethods {
    static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(4, "Santosh");
        map.put(1, "Rahul");
        map.put(3, "Jitesh");
        map.put(2, "Suhas");
        map.put(2,"Rohit");
        System.out.println(map);

        System.out.println("Size :"+map.size());
        System.out.println("Get value :"+map.get(1));
        System.out.println("Contain key :"+map.containsKey(3));
        System.out.println("Contain value :"+map.containsValue("Rahul"));

        System.out.println("Keys : "+map.keySet());
        System.out.println("Values: "+map.values());

        System.out.println("key & value :"+map.entrySet());
        System.out.println("remove :"+map.remove(4));
        System.out.println(map);

        System.out.println("replace :"+map.replace(3,"Banty"));
        System.out.println("Default value: "+map.getOrDefault(6,"Not found"));
        System.out.println("Add if absent: "+map.putIfAbsent(7,"Rohit"));

        for (Map.Entry<Integer,String> entry:map.entrySet()){
            System.out.println(entry.getKey()+" -- "+entry.getValue());
        }
    }
}
