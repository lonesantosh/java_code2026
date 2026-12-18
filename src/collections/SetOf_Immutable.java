package collections;

import java.util.Set;

public class SetOf_Immutable {
    static void main(String[] args) {

        Set<Integer> set = Set.of(10, 20, 30);
        System.out.println(set);
        System.out.println("duplicate and null values not get compile time error");
        System.out.println("Below all operation get UnsupportedOperationException");
        set.add(50);
        set.remove(10);
        set.clear();

        System.out.println(set);
    }
}
