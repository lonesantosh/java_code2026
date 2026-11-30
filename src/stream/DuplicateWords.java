package stream;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class DuplicateWords {
    static void main(String[] args) {
        String str = "Java is good and Java is powerful";

        Map<String,Long> wordCount = Arrays.stream(str.split(" "))
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));

        wordCount.entrySet()
                .stream()
                .filter(entry-> entry.getValue()>1)
                .forEach(entry->
                        System.out.println(entry.getKey()+" "+entry.getValue()));
    }
}
