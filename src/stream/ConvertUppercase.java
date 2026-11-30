package stream;

import java.util.stream.Collectors;

public class ConvertUppercase {
    static void main(String[] args) {

        String str = "welcome in java Santosh";
        String result=str.chars()
                .map(ch-> {
                    if (ch>='a' && ch <='z'){
                        return ch -32;
                    }
                    return ch;
                }).mapToObj(ch-> String.valueOf((char) ch))
                .collect(Collectors.joining());
        System.out.println(result);
    }
}
