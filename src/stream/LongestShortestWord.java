package stream;

import java.util.Arrays;
import java.util.Comparator;

public class LongestShortestWord {
    static void main(String[] args) {
        String str = "Java is a powerful programming language";
        String words[]=str.split(" ");

        String longest= Arrays.stream(words)
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        String shortest=Arrays.stream(words)
                .min(Comparator.comparingInt(String::length))
                .orElse("");

        System.out.println("Longest word: " + longest);
        System.out.println("Shortest word: " + shortest);
    }
}
