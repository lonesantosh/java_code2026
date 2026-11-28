package collections;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EvenOddByPartitionBy {

    static void main(String[] args) {

        int[] arr = {10, 15, 20, 25, 30, 33, 44};

        Map<Boolean, List<Integer>> result = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.partitioningBy(num -> num % 2 == 0));

        System.out.println("Even "+ result.get(true));
        System.out.println("Odd "+result.get(false));
    }
}
