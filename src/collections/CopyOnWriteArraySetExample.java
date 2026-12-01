package collections;

import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArraySetExample {
    static void main(String[] args) {

        CopyOnWriteArraySet<Integer> set=new CopyOnWriteArraySet();
        set.add(12);
        set.add(42);
        set.add(12);
        set.add(null);
        set.add(78);
        set.add(null);
        set.add(88);
        System.out.println(set);
    }
}
