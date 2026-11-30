package string;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByLength {
    static void main(String[] args) {

        String subjects[] = {"Java", "Spring", "API", "Microservices", "SQL", "Hibernate"};

        Map<Integer, List<String>> result= Arrays.stream(subjects)
                .collect(Collectors.groupingBy(String::length));

        System.out.println(result);
    }
}
