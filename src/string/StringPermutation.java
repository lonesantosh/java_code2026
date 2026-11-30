package string;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StringPermutation {
    public static Stream<String> permutation(String str){
        if (str.length()<=1)
        {
            return Stream.of(str);
        }
        return IntStream.range(0,str.length())
                .boxed()
                .flatMap(i-> permutation(str.substring(0,i)+str.substring(i+1)
                ).map(s-> str.charAt(i)+s));
    }
    static void main(String[] args) {
        String str="abc";
       permutation(str).forEach(System.out::println);

    }
}
