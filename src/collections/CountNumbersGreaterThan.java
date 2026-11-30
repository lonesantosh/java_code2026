package collections;

import java.util.Arrays;

public class CountNumbersGreaterThan {
    static void main(String[] args) {
        int[] arr = {10, 25, 30, 15, 40, 20, 50};

        long count= Arrays.stream(arr)
                .filter(num -> num>20)
                .count();
        System.out.println(count);
        System.out.println("-----------------");
        Arrays.stream(arr)
                .filter(num-> num >30)
                .forEach(System.out::println);
    }
}
