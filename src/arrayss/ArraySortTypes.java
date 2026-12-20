package arrayss;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class ArraySortTypes {
    static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 3};

        Arrays.sort(arr); // asc order 1,2,3,4
        System.out.println(Arrays.toString(arr));

        System.out.println("Sort array in descending order");
        int arr3[] = {5, 2, 8, 1, 3};
        int desc[] = Arrays.stream(arr3)
                .boxed()
                .sorted(Collections.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println(Arrays.toString(desc));

        System.out.println("Sort array without using in-built methods");
        int arr2[] = {5, 2, 8, 1, 3};
        for (int i = 0; i <= arr2.length - 1; i++) {
            for (int j = 0; j < arr2.length - 1; j++) {
                if (arr2[j] > arr2[j + 1]) {
                    int temp = arr2[j];
                    arr2[j] = arr2[j + 1];
                    arr2[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr2));
        int[] arr1 = {11, 5, 25, 13, 18, 21};
        int max = Arrays.stream(arr1)
                .distinct()
                .boxed()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println("second max: " + max);

    }
}
