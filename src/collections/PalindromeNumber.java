package collections;

import java.util.stream.IntStream;

public class PalindromeNumber {

    static void main(String[] args) {

        int num=1216;
        String str=String.valueOf(num);

        boolean result= IntStream.range(0,str.length()/2)
                .allMatch(i->
                        str.charAt(i)==str.charAt(str.length()-1-i));

        System.out.println(result?"Palindrome number":"Not a Plaindrome number");
    }
}
