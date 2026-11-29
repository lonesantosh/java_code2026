package stream;

import java.util.stream.IntStream;

public class PerfectNumber {
    static void main(String[] args) {

        int num=28;

        int sum= IntStream.rangeClosed(1, num/2)
                .filter(i-> num %i==0)
                .sum();

        if (num >0 && sum==num)
            System.out.println(num + " is a perfect number");
        else
            System.out.println(num + " is not a perfect number");
    }
}
