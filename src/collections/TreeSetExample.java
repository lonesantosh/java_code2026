package collections;

import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
    static void main(String[] args) {

        Set<Integer> set= new TreeSet<>();
        set.add(10);
        set.add(20);
      //  set.add(null);
        set.add(30);
        System.out.println("even single null value also not allowed");
        System.out.println(set);
    }
}
