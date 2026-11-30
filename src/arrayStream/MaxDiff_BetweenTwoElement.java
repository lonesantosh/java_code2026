package arrayStream;

import java.util.stream.IntStream;

public class MaxDiff_BetweenTwoElement {
    static void main(String[] args) {

        int arr[] = {2, 3, 10, 6, 4, 8, 1};
        //10-2=8 and 8 is max diff of any two numbers
        int result= IntStream.range(0, arr.length)
                .map(i-> IntStream.range(i+i, arr.length)
                        .map(j-> arr[j]-arr[i])
                        .max()
                        .orElse(Integer.MIN_VALUE))
                .max()
                .orElse(0);
        System.out.println("Maximum Diff :"+result);
    }
}
