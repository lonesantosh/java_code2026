package stream;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Initial_CapitalLetter {
    static void main() {
        String str = "lone santosh digambar Hello";
        String result = Arrays.stream(str.split(" "))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                .collect(Collectors.joining(" "));

        System.out.println(result);
    }
}
