package collections;

import java.util.Arrays;
import java.util.List;

public class NumberStartWith {
    static void main(String[] args) {

        List<String> names = Arrays.asList("Santosh", "Aryan", "Jitesh","Rahul","Atish");
        names.stream()
                .filter(str-> str.startsWith("A"))
                .forEach(System.out::println);

        List<Integer> list = Arrays.asList(31, 45, 32, 12, 44, 56, 3, 39);
        list.stream()
                .map(String::valueOf)
                .filter(num->num.startsWith("3"))
                .forEach(System.out::println);

        int[] arr = {24,17,35,48,77,37,21};
       Arrays.stream(arr)
                .mapToObj(String::valueOf)
                .filter(num-> num.startsWith("2"))
                .forEach(System.out::println);

    }
}
