package collections;

import java.util.*;
import java.util.stream.Collectors;

public class SortArrayList {
    static void main(String[] args) {

        List<Integer> list= Arrays.asList(10,20,50,70,40);

        Collections.sort(list);
        System.out.println("Ascending order: "+list);

        list.sort(Comparator.reverseOrder());
        System.out.println("Descending order: "+list);

        System.out.println("Using stream");
        ArrayList<Integer>  result=list.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toCollection(ArrayList::new));
        System.out.println(result);



    }
}
