package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class RemoveElement_FromList {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(33, 22, 77, 88,99));
//it throws ConcurrentModificationException exception
      /*  for (Integer num:list){
            if (num==77){
                list.remove(num);
            }
        } */
        System.out.println("above for loop throw an error while removing");
        Iterator<Integer> itr=list.iterator();

        while (itr.hasNext()){
            Integer num= itr.next();
            if (num==77){
                itr.remove();
            }
        }
        System.out.println(list);

        list.removeIf(no-> no==99);
        System.out.println(list);

        System.out.println("User reverse for to delete any element");
        for (int i= list.size()-1;i>0;i--){
            if (list.get(i)==88){
                list.remove(i);
            }
        }
        System.out.println(list);
    }
}
