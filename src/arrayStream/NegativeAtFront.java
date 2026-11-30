package arrayStream;

import java.util.Arrays;
import java.util.stream.IntStream;

public class NegativeAtFront {
    static void main(String[] args) {
        int arr[] = {11, -2, 15,-33,44, -4, 78,5, -6};

        int result[]= IntStream.concat(
                Arrays.stream(arr).filter(no-> no<0),
                Arrays.stream(arr).filter(no-> no>=0)
        ).toArray();

        System.out.println(Arrays.toString(result));
    }
}
