package stream;

import java.util.stream.Collectors;

public class CountVowelsConsonants {
    static void main(String[] args) {

        String name = "welcome in java";
        name=name.toLowerCase();

        String vowels=name.chars()
                .mapToObj(ch-> (char)ch)
                .filter(Character::isLetter)
                .filter(ch-> "aeiou".indexOf(ch) != -1)
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        System.out.println(vowels);

        String consonants=name.chars()
                .mapToObj(ch-> (char)ch)
                .filter(Character::isLetter)
                .filter(ch->"aeiou".indexOf(ch) ==-1)
                .map(String::valueOf)
                .collect(Collectors.joining(","));
        System.out.println(consonants);
    }
}
