package collections;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseString {
    static void main() {

        String str="Welcome in Java";

        String rev= IntStream.range(0,str.length())
                .mapToObj(i-> String.valueOf(str.charAt(i)))
                .reduce("",(a,b)->b+a);
        System.out.println(rev);

    }
}
