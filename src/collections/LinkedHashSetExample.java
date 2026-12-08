package collections;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class LinkedHashSetExample {
    static void main(String[] args) {

        Set<Integer> list=new LinkedHashSet<>();
        list.add(10);
        list.add(20);
        list.add(null);
        list.add(10);
        list.add(30);
        list.add(null);
        System.out.println("Only one null allowed and duplicate not allowed");
        System.out.println(list);

        Set<Integer> set =
                new LinkedHashSet<>(List.of(10, 20, 30, 40,60));

        System.out.println(set);
    }
}
