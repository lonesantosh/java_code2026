package collections;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Sort_HashMapKey {
    static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(3, "Java");
        map.put(1, "Spring");
        map.put(5, "Kafka");
        map.put(2, "Hibernate");
        map.put(4, "Microservices");

        System.out.println(map);

        Map<Integer, String> result =map.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByKey(
                        Collections.reverseOrder()))
                .collect(Collectors.toMap(Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a,b)->a, LinkedHashMap::new));
        System.out.println(result);

    }
}
