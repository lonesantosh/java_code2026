package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommonFromTwoList {
    static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7,1);

        List<Integer> result= new ArrayList<>(list1);

        result.retainAll(list2);

        System.out.println(result);
    }
}
