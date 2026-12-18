package collections;

import java.util.Map;

public class MapOf_Immutable {
    static void main(String[] args) {

        Map<Integer, String> map = Map.of(
                1, "Java",
                2, "Spring",
                3, "Hibernate"
        );
        System.out.println(map);
        map.put(4, "Kafka");
        map.remove(1);
        map.put(1, "Python");
        map.replace(1, "Python");
        System.out.println(map);
    }
}
