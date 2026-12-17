package interview;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafe_Iterator {
    static void main(String[] args) {
        CopyOnWriteArrayList<Integer> list =new CopyOnWriteArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            Integer value = itr.next();
            System.out.println(value);
            if (value == 20) {
                list.remove(value);
            }
        }
        System.out.println("Final List: " + list);
    }
}
