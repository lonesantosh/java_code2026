package arrayStream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateElement {
    static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 2, 5, 3, 6,4};

        Set<Integer> set= new HashSet<>();

        Set<Integer> duplicates = Arrays.stream(arr)
                .filter(num -> !set.add(num))
                .boxed()
                .collect(Collectors.toSet());
        System.out.println(duplicates);

    }
}
