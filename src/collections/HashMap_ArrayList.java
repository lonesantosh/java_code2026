package collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HashMap_ArrayList {
    static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Java");
        map.put(2, "Spring");
        map.put(3, "Kafka");

        List<String> list = new ArrayList<>(map.values());
        System.out.println(list);

        ArrayList<Integer> data = new ArrayList<>(map.keySet());
        System.out.println(data);

        List<Map.Entry<Integer,String>> list1=map.entrySet()
                .stream()
                .toList();
        System.out.println(list1);

    }
}
