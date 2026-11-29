package stream;

import java.util.stream.Stream;

public class Fibonacci {
    record FibonacciPair(long first,long second){}

    static void main(String[] args) {

        int num=10;
    Stream.iterate(new FibonacciPair(0,1),
            pair-> new FibonacciPair(
                    pair.second(), pair.first()+ pair.second()
            )).limit(num)
            .map(FibonacciPair::first)
            .forEach(System.out::println);
    }
}
