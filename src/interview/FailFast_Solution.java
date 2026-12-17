package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class FailFast_Solution {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

        Iterator<Integer> itr = list.iterator();
        while (itr.hasNext()) {
            Integer num = itr.next();
            if (num == 20) {
                itr.remove();
            }
        }
        System.out.println(list);
        List<Integer> list1 = new ArrayList<>(Arrays.asList(111, 222, 333, 444));
        for (int i = 0; i < list.size(); i++) {
            if (list1.get(i) == 111) {
                list1.remove(i);
            }
        }
        System.out.println(list1);

        List<Integer> list2 = new ArrayList<>(Arrays.asList(11, 22, 33, 44));

        list2.removeIf(num -> num == 33);
        System.out.println(list2);
    }
}
