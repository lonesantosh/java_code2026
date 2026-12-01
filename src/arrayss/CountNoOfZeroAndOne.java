package arrayss;

import java.util.Arrays;
import java.util.List;

public class CountNoOfZeroAndOne {
    static void main(String[] args) {
        // 1=6, 0=5
        List<Integer> num = Arrays.asList(1, 0, 1, 0, 1, 1, 0, 0, 1, 0, 1);

        Long count = num.stream().count();
        System.out.println(count);

        long countZero = num.stream().filter(n -> n == 0).count();
        long countOnes = num.stream().filter(n -> n == 1).count();
        System.out.println("zero: " + countZero + " Ones :" + countOnes);

        int zero = 0;
        int one = 0;

        for (int data : num) {
            if (data == 0)
                zero++;
            else if (data == 1)
                one++;
        }
        System.out.println("Zero:"+zero+" One:"+one);
    }
}
