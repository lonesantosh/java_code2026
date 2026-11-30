package arrayStream;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class ElementFrequency {
    static void main(String[] args) {
        int arr[] = {1, 2, 3, 2, 4, 1, 2, 5};

        Map<Integer,Long> result= Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(num-> num,Collectors.counting()));

        System.out.println(result);
    }
}
