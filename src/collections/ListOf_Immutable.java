package collections;

import java.util.List;

public class ListOf_Immutable {
    static void main(String[] args) {
        List<String> list = List.of("Java", "Spring", "Hibernate");
        System.out.println(list);

        System.out.println("Duplicate allowed but null not allowed");
        list.add("Kafka");
        list.remove("Java");
        list.set(0, "Python");
        System.out.println(list);
    }
}
