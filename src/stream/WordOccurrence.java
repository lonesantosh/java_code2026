package stream;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class WordOccurrence {
    static void main(String[] args) {

        String str = "welcome in java and welcome java spring boot";

        Map<String,Long> result=Arrays.stream(str.split(" "))
        .filter(word-> !word.isEmpty())
        .collect(Collectors.groupingBy(
                word-> word,Collectors.counting()
        ));

        result.forEach((word,count)-> System.out.println(word+" = "+count));
    }
}
