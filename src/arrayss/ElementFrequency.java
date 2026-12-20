package arrayss;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class ElementFrequency {
    static void main(String[] args) {
        int arr[] = {1, 2, 3, 2, 4, 1, 2, 5};

        Map<Integer,Integer> map=new HashMap<>();
        for (int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        map.forEach((key,value)-> System.out.println(key+" = "+value));
        System.out.println("Only duplicate records");
        for (Map.Entry<Integer,Integer> entry:map.entrySet()){
            if (entry.getValue()>1){
                System.out.println(entry.getKey()+" --> "+ entry.getValue());
            }
        }
    }
}
