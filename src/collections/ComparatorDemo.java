package collections;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {
    static void main(String[] args) {
        List<Integer> list= Arrays.asList(10,50,30,20,70);

        list.sort(new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                return a-b;// or b-a for Desc
            }
        });
        System.out.println(list);
    }
}
