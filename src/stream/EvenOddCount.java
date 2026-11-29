package stream;

import java.util.Arrays;
import java.util.stream.Collectors;

public class EvenOddCount {
    static void main(String[] args) {

        int[] arr = {10, 15, 20, 25, 30, 35};

        long evenCount= Arrays.stream(arr)
                .filter(num-> num%2==0)
                .count();

        long oddCount=Arrays.stream(arr)
                .filter(num-> num %2 !=0)
                .count();
        System.out.println("Even count: " + evenCount+ " Odd count: "+oddCount);

        int numbers[]={11,2,3,7,9,24,36,44,25,33,47};

        var result=Arrays.stream(numbers)
                .boxed()
                .collect(Collectors.groupingBy(
                        num-> num%2==0?"Even":"Odd",Collectors.counting()
                        ));
        System.out.println(result);
    }
}
