package collections;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {
    static void main(String[] args) {
        String str = "java spring java kafka spring java";
        String words[] = str.split(" ");

        Map<String,Integer> map=new HashMap<>();
        for (String data:words){
            map.put(data,map.getOrDefault(data,0)+1);
        }
        System.out.println(map);
    }
}
