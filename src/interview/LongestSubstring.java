package interview;

import java.util.stream.IntStream;

public class LongestSubstring {
    static void main(String[] args) {

        String str = "abcmabcbbmk";
//LongestSubstring mean it remove duplicate and whatever string is unique return that with length
        String result= IntStream.range(0,str.length())
                .mapToObj(i-> str.substring(i))
                .map(s->IntStream.range(0,s.length())
                        .mapToObj(s::charAt)
                        .distinct()
                        .limit(s.length())
                        .collect(StringBuilder::new,StringBuilder::append,StringBuilder::append)
                        .toString())
                .filter(s-> !s.isEmpty())
                .max((s1,s2)->Integer.compare(s1.length(),s2.length()))
                .orElse("");
        System.out.println("Longest substring: " + result);
        System.out.println("Length: " + result.length());
    }
}
