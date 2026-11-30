package stream;

import java.util.Map;
import java.util.stream.Collectors;

public class CharacterWithCount {
    static void main(String[] args) {
        String str = "aaabccdee";
       Map<Character,Long> result=str.chars()
                .mapToObj(ch-> (char) ch)
                .collect(Collectors.groupingBy(ch-> ch,Collectors.counting()));

       String out=result.entrySet()
        .stream()
        .map(entry-> entry.getKey()+""+entry.getValue())
        .collect(Collectors.joining());
        System.out.println(out);
    }
}
