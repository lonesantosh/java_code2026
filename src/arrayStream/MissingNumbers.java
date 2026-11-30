package arrayStream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingNumbers {
    static void main(String[] args) {
        int arr[] = {1, 2, 4, 6, 8, 10};
        int max = 10;
        Set<Integer> set= Arrays.stream(arr)
                .boxed()
                .collect(Collectors.toSet());

        IntStream.rangeClosed(1,max)
                .filter(num-> !set.contains(num))
                .forEach(System.out::println);
    }
}
