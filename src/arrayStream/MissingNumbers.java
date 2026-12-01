package arrayStream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingNumbers {
    static void main(String[] args) {
        int arr[] = {1, 2, 4, 1,6, 8, 11,4,6};
        int max = 10;
        Set<Integer> set= Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toSet());

        IntStream.rangeClosed(1,max)
                .filter(num-> !set.contains(num))
                .forEach(System.out::println);

        System.out.println("Duplicate numbers:");
        Arrays.stream(arr)
                .filter(num-> Arrays.stream(arr)
                        .filter(n-> n==num)
                        .count()>1)
                .distinct()
                .forEach(num-> System.out.println(num+" "));
    }
}
