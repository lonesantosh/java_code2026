package arrayStream;

import java.util.Arrays;
import java.util.Collections;

public class SecondMaxNumber {
    static void main(String[] args) {
        int[] arr = {11, 5, 25, 13, 18};
        int secondMax= Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Collections.reverseOrder())
                //.sorted((a,b)->b-a)
                .skip(1)
                .findFirst()
                .orElseThrow();
        System.out.println("Second max number: "+secondMax);
//.sorted() --> it default work as asc. to get second min use this
    }
}
