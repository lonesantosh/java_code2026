package string;

import java.util.HashSet;
import java.util.Set;

public class CommonCharacters  {

    static void main(String[] args) {

        String str1 = "Welcome in java world";
        String str2 = "Java";

        Set<Character> set= new HashSet<>();
        for (char ch: str1.toCharArray()){
            set.add(ch);
        }
        Set<Character> common= new HashSet<>();
        for (char ch:str2.toCharArray()){
        if (set.contains(ch)){
            common.add(ch);
        }
        }
        System.out.println(common);
    }
}
