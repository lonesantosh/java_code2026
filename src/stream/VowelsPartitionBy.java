package stream;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class VowelsPartitionBy {
    static void main(String[] args) {

        String str = "welcome in java";
        str=str.toLowerCase();

        Map<Boolean, List<Character>> result = str.chars()
                .mapToObj(ch -> (char) ch)
                .filter(Character::isLetter)
                .collect(Collectors.partitioningBy(
                        ch -> "aeiou".indexOf(ch) != -1,
                        Collectors.toList()
                ));
        System.out.println("Vowels: "+result.get(true));
        System.out.println("Consonants: "+result.get(false));

        List<Character> vowels=result.get(true);
        List<Character> consonants=result.get(false);

        System.out.println("Vowels: " + vowels+ " and count is "+vowels.size());
        System.out.println("Consonants: " + consonants+ " and count is "+consonants.size());
    }
}
