package arrayss;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ShiftEvenOddOneSide {
    static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
        // output [1, 3, 5, 7, 2, 4, 6, 8]

        List<Integer> list = Stream.concat(Arrays.stream(arr).filter(n -> n % 2 != 0).boxed(),
                        Arrays.stream(arr).filter(n -> n % 2 == 0).boxed())
                .collect(Collectors.toList());
        System.out.println(list);
        System.out.println("using for loop");

        for (int num : arr) {
            if(num%2 !=0)
                System.out.print(num+" ");
        }

        for(int num:arr) {
            if(num%2==0)
                System.out.print(num+" ");
        }
    }
}
