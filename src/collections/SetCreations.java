package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SetCreations {
    static void main(String[] args) {
        Set<Integer> set=Set.of(1,2,3,4);// null not allowed
       Set<Integer> set1= new HashSet<>(Arrays.asList(11,22,null,33,22));
       Set<Integer> set2 = new HashSet<>(List.of(10,20,30,10));// null not allowed
        Set<Integer> set3= Stream.of(55,66,null,77,55)
                .collect(Collectors.toSet());

        System.out.println("Set.of() duplicate not allowed : "+set);
       System.out.println("HashSet remove duplicate automatically : "+set1);
      System.out.println("List.of() duplicate allowed : "+set2);
       System.out.println("Using Stream duplicate not allowed : "+set3);
    }
}
