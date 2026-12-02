package stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class IntermediateOperations {
    static void main(String[] args) {

        List<Integer> list= Arrays.asList(1,2,3,4,6);
        list.stream()
                .filter(n->n%2==0)
                .forEach(System.out::println);

        List<String> names=Arrays.asList("Santosh","Atish","Jitesh","Rohit");

        names.stream()
                //.map(nam->nam.toUpperCase())
                .map(String::toUpperCase)
                .forEach(System.out::println);

        List<Integer> data=Arrays.asList(2,3,4,5,6);

        Integer sum=data.stream().reduce(0, (a,b)->a+b);

        System.out.println(sum);

        List<Integer> squre=list.stream()
                .map(n->n*n)
                .collect(Collectors.toList());
        System.out.println("Squre stream");
        System.out.println(squre);

        System.out.println("Sorted");
        List<Integer> sorted=Arrays.asList(5,3,4,2,7,6);
        sorted.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }
}
