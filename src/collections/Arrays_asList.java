package collections;

import java.util.Arrays;
import java.util.List;

public class Arrays_asList {
    static void main(String[] args) {

        List<Integer> list= Arrays.asList(10,20,30,40,20);

        System.out.println(list);
        list.add(50);
        list.remove(20);
        list.set(0,111);
        System.out.println("Only update value is allowed here");
        System.out.println(list);
    }
}
