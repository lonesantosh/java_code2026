package collections;

import java.util.stream.IntStream;

public class PalindromeString {
    static void main(String[] args) {

        String str="Level".toLowerCase();
        boolean result= IntStream.range(0,str.length()/2)
                .allMatch(i->
                        str.charAt(i)==str.charAt(str.length()-1-i));

        System.out.println(result?"Palindrome string":"Not a palindrome string");
    }
}
