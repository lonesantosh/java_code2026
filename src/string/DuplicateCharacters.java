package string;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacters {
    static void main(String[] args) {
        String str = "programming";

        Map<Character,Integer> map=new HashMap<>();

        for (char ch:str.toCharArray()){
            if (ch !=' '){
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }
        System.out.println(map);

        for (Map.Entry<Character,Integer> entry:map.entrySet()){
            if (entry.getValue()==2){
                System.out.println(entry.getKey()+ " = "+entry.getValue());
               // System.out.print("Duplicate characters are "+entry.getKey());
           return; // when we use return that mean only first duplicate character return
            }
        }
    }
}
