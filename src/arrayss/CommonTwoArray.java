package arrayss;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class CommonTwoArray {
    static void main(String[] args) {
        int arr1[] = {1, 4, 7, 2, 3, 5};
        int arr2[] = {3, 6, 7,4};

        Set<Integer> set = Arrays.stream(arr1)
                .boxed()
                .collect(Collectors.toSet());
        Set<Integer> common = Arrays.stream(arr2)
                .boxed()
                .filter(set::contains)
                .collect(Collectors.toSet());
        System.out.println(common);

        System.out.println("common element from two array");
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.println(arr1[i]);
                    break;
                }
            }
        }


    }
}
