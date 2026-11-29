package stream;

import java.util.stream.IntStream;

public class LCM_GCD {

    static void main(String[] args) {

        int a=12;
        int b=18;

        int gcd= IntStream.rangeClosed(1, Math.min(a,b))
                .filter(i-> a%i==0 && b %i==0)
                .max()
                .orElse(1);

        int lcm=(a/gcd)*b;

        System.out.println("GCD(Greatest Common Divisor) "+gcd);
        System.out.println("LCM(Least Common Multiple) "+lcm);
    }
}
