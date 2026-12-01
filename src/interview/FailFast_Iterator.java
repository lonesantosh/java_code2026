package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class FailFast_Iterator {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        Iterator<Integer> it = list.iterator();
//It remove 10,20 but when it reach to 30 it throws UnsupportedOperationException
       while (it.hasNext()) {
            Integer num = it.next();
            if (num == 30) {
                list.remove(num);
            }
            System.out.println(num);
        }
        System.out.println(list);

       /* System.out.println("Correct way to resolve it ");
        while (it.hasNext()) {
            Integer num = it.next();
            if (num == 30) {
                it.remove();
            }
            System.out.println(num);
        }
        System.out.println("After delete element: "+list);

        */
    }
}
