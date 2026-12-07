package arrayStream;

import java.util.Arrays;

public class TwoDArray_SingleOutput {
    static void main(String[] args) {
        int arr[][]={{1,2,3},{4,5,6}};

        int result[]= Arrays.stream(arr)
                .flatMapToInt(Arrays::stream)
                .toArray();

        System.out.println(Arrays.toString(result));
    }
}
