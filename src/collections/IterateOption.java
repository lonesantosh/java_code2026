package collections;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class IterateOption {
    static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Kafka");
        map.put(4, "SQL");
        map.put(5, "Angular");

        map.forEach((key,val)-> System.out.println(key+" "+val));
        System.out.println("Iterate using entrySet()");
        for (Map.Entry<Integer,String> entry:map.entrySet()){
            System.out.println(entry.getKey()+" "+ entry.getValue());
        }
        System.out.println("Iterate using keySet() with key & value");
        for (Integer key :map.keySet()){
            System.out.println(key+" = "+map.get(key));
        }
        System.out.println("Get only value");
        for (String value : map.values()) {
            System.out.println(value);
        }

        System.out.println("Using Iterator ");
        Iterator<Map.Entry<Integer,String>> itr=map.entrySet().iterator();
        while (itr.hasNext()){
            Map.Entry<Integer,String> entry=itr.next();
            System.out.println(entry.getKey()+" "+entry.getValue());
        }
        System.out.println("Using stream api");
        map.entrySet()
                .stream()
                .forEach(entry-> System.out.println(entry.getKey()+" = "+entry.getValue()));

        System.out.println("Using keySet()");
        map.keySet()
                .stream()
                .forEach(key-> System.out.println(key+" = "+map.get(key)));
    }
}
