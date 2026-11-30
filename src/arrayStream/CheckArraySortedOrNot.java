package arrayStream;

import java.util.stream.IntStream;

public class CheckArraySortedOrNot {
    static void main(String[] args) {

        int arr1[] = {8, 2, 3, 4, 5};
        boolean ascOrder=IntStream.range(0,arr1.length-1)
                .allMatch(i-> arr1[i] <=arr1[i+1]);
        System.out.println("Array is sorted or not :"+ascOrder);

        int arr[] = {9, 7, 5, 3, 1};
        boolean descOrder= IntStream.range(0, arr.length-1)
                .allMatch(i-> arr[i]>= arr[i+1]);

        System.out.println("Array is DESC or not: "+descOrder);
    }
}
