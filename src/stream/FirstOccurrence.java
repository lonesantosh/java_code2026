package stream;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstOccurrence {
    static void main(String[] args) {
        String name="abccdabdefg";

        Character firstOccurrence=name.chars()
                .mapToObj(ch-> (char)ch)
                .collect(Collectors.groupingBy(ch-> ch, LinkedHashMap::new,Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e-> e.getValue()==1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        System.out.println("First occurrence is : "+firstOccurrence);
    }
}
