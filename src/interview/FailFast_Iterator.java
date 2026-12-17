package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class FailFast_Iterator {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            Integer value = itr.next();
            System.out.println(value);
            if (value == 20) {
                list.remove(value); // Structural modification
            }
        }
    }
}
