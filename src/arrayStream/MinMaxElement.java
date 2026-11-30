package arrayStream;

import java.util.Arrays;
import java.util.IntSummaryStatistics;

public class MinMaxElement {
    static void main(String[] args) {
        int[] arr = {10, 5, 25, 3, 18};

        int max= Arrays.stream(arr).max().getAsInt();
        int min=Arrays.stream(arr).min().getAsInt();
        int sum=Arrays.stream(arr).sum();

        System.out.println("Max :"+max+" Min: "+min+" Sum of array is :"+sum);

        IntSummaryStatistics stats=Arrays.stream(arr)
                .summaryStatistics();

        System.out.println("Max element :"+stats.getMax());
        System.out.println("Min element :"+stats.getMin());
        System.out.println("Sum of arrays is : "+stats.getSum());
        System.out.println("Average of array element:"+stats.getAverage());
        System.out.println("Total element in array :"+stats.getCount());

    }
}
