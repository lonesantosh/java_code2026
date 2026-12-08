package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    static void main(String[] args) {

        Map<Integer,String> map=new HashMap<>();
        map.put(1,"Santosh");
        map.put(2,"Atish");
        map.put(3,"Jitesh");
        map.put(1,"Rahul");//override value
        System.out.println(map);
        map.put(null,"Suhas");
        map.put(4,null);
        map.put(null,"Deepak");
        map.put(5,null);
        System.out.println("only 1 null Key allowed & multiple null values allowed");
        System.out.println(map);

        for (Map.Entry<Integer,String> entry: map.entrySet()){
            System.out.println(entry.getKey()+" --- "+entry.getValue());
        }
    }
}
