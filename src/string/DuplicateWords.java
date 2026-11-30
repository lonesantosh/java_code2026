package string;

import java.util.HashMap;
import java.util.Map;

public class DuplicateWords {
    static void main(String[] args) {
        String str = "Java is good and Java is powerful";
        String words[]=str.toLowerCase().split(" ");

        Map<String,Integer> map=new HashMap<>();

        for (String data:words){
            map.put(data,map.getOrDefault(data,0)+1);
        }

        for (Map.Entry<String,Integer> entry:map.entrySet()){
            if (entry.getValue()>1){
                System.out.println(entry.getKey()+" "+entry.getValue());
            }
        }
    }
}
