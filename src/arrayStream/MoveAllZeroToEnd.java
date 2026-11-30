package arrayStream;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MoveAllZeroToEnd {
    static void main(String[] args) {
        int arr[] = {11,0, 14, 0, 3, 0,17,0,5,12};

        int result[]= IntStream.concat(
                Arrays.stream(arr).filter(no-> no !=0),
                Arrays.stream(arr).filter(no-> no==0)
        ).toArray();
        System.out.println(Arrays.toString(result));
    }
}
