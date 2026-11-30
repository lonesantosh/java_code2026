package string;

import java.util.Arrays;

public class UpperLowerCase {
    static void main(String[] args) {

        String names[]={"Santosh","lone","raHuL","jiTEsh"};

        String upper[]=Arrays.stream(names)
                .map(String::toUpperCase)
                .toArray(String[]::new);
        System.out.println(Arrays.toString(upper));

        String lower[]=Arrays.stream(names)
                .map(String::toLowerCase)
                .toArray(String[]::new);
        System.out.println(Arrays.toString(lower));

    }
}
