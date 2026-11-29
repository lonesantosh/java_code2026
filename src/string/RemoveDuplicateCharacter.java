package string;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateCharacter {
    static void main(String[] args) {

        String str = "java programming";

        Set<Character> set=new LinkedHashSet<>();
        for (int i=0;i<str.length();i++){
            set.add(str.charAt(i));
        }
        StringBuilder result=new StringBuilder();
        for (char ch:set){
            result.append(ch);
        }
        System.out.println(result);
    }
}
