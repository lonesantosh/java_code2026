package stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamCreation {
    static void main(String[] args) {
        int arr[]= {1,2,3,4,5,6};
        IntStream intStream=Arrays.stream(arr);
        intStream.forEach(System.out::println);

        System.out.println("==============");
        Integer arr1[]= {1,2,3,4,5};

        Stream<Integer> as=Stream.of(arr1);
        as.forEach(System.out::println);

        System.out.println("list stream");
        List<Integer> list= Arrays.asList(8,9,3,7,2,4);
        list.stream().forEach(System.out::println);
    }
}
