package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FailFast_Iterator1 {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        for (Integer num : list) {
            if (num == 20) {
                list.remove(num);
            }
        }
        System.out.println(list);
    }
}
