package collections;

import java.util.*;

public class ListToSet {
    static void main(String[] args) {

        List<Integer> list= Arrays.asList(10,20,10,33,40,50);


        Set<Integer> set= new HashSet<>(list);
        System.out.println(set);

        List<Integer> demo = new ArrayList<>(Arrays.asList(10, 20, 10, 33, 40, 50,77));
        System.out.println(demo);
    }
}
