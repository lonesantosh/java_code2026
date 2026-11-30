package stream;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommonCharacters {
    static void main(String[] args) {
        String str1 = "Welcome in java world";
        String str2 = "java";

        Set<Character> set = new HashSet<>();
    str1.chars()
            .mapToObj(ch-> (char) ch)
            .forEach(set::add);

        List<Character> common=str2.chars()
                .mapToObj(ch->(char) ch)
                .filter(set::contains)
                .distinct()
                .toList();

        System.out.println(common);
    }
}
