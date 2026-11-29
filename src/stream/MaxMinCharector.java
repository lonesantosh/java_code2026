package stream;

import java.util.Map;
import java.util.stream.Collectors;

public class MaxMinCharector {
    static void main(String[] args) {

        String str = "welcome a in java";

        Map<Character, Long> map = str.chars()
                .filter(ch -> ch != ' ')
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        ch -> ch, Collectors.counting()));

        Map.Entry<Character,Long> maxChar=
                map.entrySet().stream()
                        .max(Map.Entry.comparingByValue())
                        .get();

        Map.Entry<Character, Long> minChar = map.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .get();

        System.out.println("Maximum char: "+maxChar);
        System.out.println("Mininum char"+minChar);
    }
}
