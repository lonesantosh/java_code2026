package arrayStream;

import java.util.Arrays;
import java.util.stream.IntStream;

public class RotateArrayByPositions {
    static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};
        int k = 2;
        int no= arr.length;

        System.out.println("Rotate array from last 3 to front... Right to left");

        int rotateRight[]= IntStream.range(0,no)
                .map(i-> arr[(i-k+no)%no])
                .toArray();
        System.out.println(Arrays.toString(rotateRight));

        System.out.println("Rotate array from front 3 to end... Left to right");

        int rotateLeft[]=IntStream.range(0,no)
                .map(i-> arr[(i+k)%no])
                .toArray();
        System.out.println(Arrays.toString(rotateLeft));


    }
}
