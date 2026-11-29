package stream;

import java.util.stream.Collectors;

public class RemoveDuplicateCharacter {

    static void main(String[] args) {

    String str = "programming java";
    String result=str.chars()
            .distinct()
            .mapToObj(ch-> String.valueOf((char)ch))
            .collect(Collectors.joining());
    System.out.println(result);
    }
}
