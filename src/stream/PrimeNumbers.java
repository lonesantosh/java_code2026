package stream;

import java.util.stream.IntStream;

public class PrimeNumbers {
    static void main() {


        IntStream.rangeClosed(2,50)
                .filter(num ->
                        IntStream.rangeClosed(2,(int) Math.sqrt(num))
                                .noneMatch(i-> num %i==0))
                .forEach(System.out::println);

        int sum =IntStream.rangeClosed(2,50)
                .filter(num ->
                        IntStream.rangeClosed(2,(int) Math.sqrt(num))
                                .noneMatch(i-> num %i==0))
                .sum();
        System.out.println("sum of prime number: "+sum);
    }
}
