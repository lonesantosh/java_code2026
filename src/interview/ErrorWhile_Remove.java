package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ErrorWhile_Remove {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        System.out.println("Before remove: "+list);
        list.remove(2); // pass index number to remove
        System.out.println("After remove: "+list);
        System.out.println("------above list ------");

        List<Integer> list1 = new ArrayList<>(Arrays.asList(11, 22, 33, 44));
        System.out.println("Before remove: "+list1);
        list1.remove(Integer.valueOf(22));
        System.out.println("After remove: "+list1);
        System.out.println("------above list 1------");

        List<Integer> list3 = new ArrayList<>(Arrays.asList(33, 22, 77, 88,99));
        System.out.println("Before remove: "+list3);
        for (int i= list3.size()-1;i>0;i--){
            if (list3.get(i)==99){
                list3.remove(i);
            }
        }
        System.out.println("After remove: "+list3);
        System.out.println("------above list 3 ------");

        List<Integer> list4 = new ArrayList<>(Arrays.asList(333, 222, 777));

        for (int i = 0; i < list.size(); i++) {
            if (list4.get(i) == 777) {
                list4.remove(i);
            }
        }
        System.out.println(list4);

        System.out.println("Only get error when we remove element using advanced for loop");
        List<Integer> list2 = new ArrayList<>(Arrays.asList(33, 22, 77, 88,99));
//while removing it throw ConcurrentModificationException exception
        for (Integer num:list2){
            if (num==77){
                list2.remove(num);
            }
        }
    }
}
