package collections;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ListToMap {
    static void main(String[] args) {

        List<String> list = Arrays.asList("Java", "Spring", "Hibernate");

        Map<Integer,String> map= IntStream.range(0,list.size())
                .boxed()
                .collect(Collectors.toMap(i-> i,
                        str->list.get(str)));
        System.out.println(map);
    }
}
