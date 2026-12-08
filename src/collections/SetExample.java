package collections;

import java.util.HashSet;
import java.util.Set;

public class SetExample {
    static void main(String[] args) {

        Set<Integer> set=new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(10);
        set.add(null);
        set.add(30);
        set.add(null);
        set.add(40);
        System.out.println("Duplicate not allowed, only one null allowed");
        System.out.println(set);

        set.parallelStream().forEach(System.out::println);
    }
}
