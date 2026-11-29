package stream;

import java.util.stream.LongStream;

public class Factorial {

    static void main(String[] args) {
        int num=5;

        long factorial =LongStream.rangeClosed(1,num)
                .reduce(1,(a,b)-> a*b);
        System.out.println(factorial);
    }
}
