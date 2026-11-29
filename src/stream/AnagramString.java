package stream;

import java.util.stream.Collectors;

public class AnagramString {

    static void main(String[] args) {

        String str1 = "heart";
        String str2 = "earth";

        String s1=str1.toLowerCase()
                .chars()
                .sorted()
                .mapToObj(ch-> String.valueOf((char)ch))
                .collect(Collectors.joining());

        String s2=str2.toLowerCase()
                .chars()
                .sorted()
                .mapToObj(ch->String.valueOf((char)ch))
                .collect(Collectors.joining());

        System.out.println(s1.equals(s2) ?"Anagram":"Not Anagram");
    }
}
