package stream;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseEachWord {
    static void main(String[] args) {

        String str = "welcome to java Santosh";
        String result= Arrays.stream(str.split(" "))
                .map(word-> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(result);
    }
}
