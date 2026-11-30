package stream;

import java.util.stream.IntStream;

public class StringRotation {
    static void main(String[] args) {

        String str1 = "ABCD";
        String str2 = "CDAB";

        boolean rotation=str1.length()==str2.length()
                && IntStream.range(0,str1.length())
                .anyMatch(i-> (str1.substring(i)+str1.substring(0,i))
                        .equals(str2));

        System.out.println(rotation?"Strings are rotations":"Strings are not rotations");

    }
}
