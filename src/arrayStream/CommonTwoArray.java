package arrayStream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonTwoArray {
    static void main(String[] args) {
        int arr1[] = {1, 2, 3, 4, 5};
        int arr2[] = {3, 4, 5, 6, 7};

        List<Integer> common= Arrays.stream(arr1)
                .filter(no-> Arrays.stream(arr2)
                        .anyMatch(b-> b==no))
                .distinct()
                .boxed()
                .toList();
        System.out.println(common);
    }
}
