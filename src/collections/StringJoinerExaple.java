package collections;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;
import java.util.stream.Collectors;

public class StringJoinerExaple {
    static void main(String[] args) {

        StringJoiner sj=new StringJoiner(",","[","]");
        sj.add("A").add("B").add("C");
        System.out.println(sj);

        StringJoiner sj2=new StringJoiner(":","{","}");
        sj2.add("P").add("Q");
        System.out.println(sj2);

        sj.merge(sj2);
        System.out.println(sj);//A,B,C,P:Q

        List<String> list = Arrays.asList("Java", "Spring", "Hibernate");

        String result = list.stream()
                .collect(Collectors.joining(",", "[", "]"));
        System.out.println(result);
    }
}
