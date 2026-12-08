package collections;

import java.util.ArrayList;
import java.util.Collections;

public class ListExample {
    static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);
        list.add(40);
      //  list.add(null);
        System.out.println("null values not allowed & insertion order");
        System.out.println("ArrayList: " + list);
        list.add(1,15);
        System.out.println(list);

        System.out.println("Element at index 2:"+list.get(2));
        list.set(1,22);
        System.out.println("After update :"+list);
        System.out.println("Remove element: "+list.remove(1));

        list.remove(Integer.valueOf(20));
        System.out.println("Remove by value"+list);
        System.out.println("search element: "+list.contains(30));
        System.out.println("index of element :"+list.indexOf(30));
        System.out.println("Size of list :"+list.size());
        Collections.sort(list);
        Collections.reverse(list);
        System.out.println(list);
//        list.clear();
//        System.out.println(list);
    }
}
