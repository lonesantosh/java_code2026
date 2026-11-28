package collections;

import java.util.Arrays;

public class EvenOddArray {
    static void main(String[] args) {

        int arr[]= {10, 15, 20, 25, 30, 33, 44};


        Arrays.stream(arr)
                .filter(num-> num%2==0)
                .forEach(num -> System.out.print(num+" "));

        System.out.println();
        Arrays.stream(arr)
                .filter(num->num %2 !=0)
                .forEach(num -> System.out.print(num+" "));
    }
}
