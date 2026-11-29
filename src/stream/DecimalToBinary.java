package stream;

import java.util.stream.IntStream;

public class DecimalToBinary {
    static void main(String[] args) {

        int num=10;

        String binary= IntStream.iterate(num,n-> n>0,n-> n/2)
                .map(n-> n %2)
                .mapToObj(String::valueOf)
                .reduce("",(a,b)->b+a);
        System.out.println("Binary "+binary);
    }
}
