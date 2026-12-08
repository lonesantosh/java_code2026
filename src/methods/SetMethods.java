package methods;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SetMethods {
    static void main(String[] args) {

        Set<Integer> set1=new HashSet<>();
        set1.add(10);
        set1.add(20);
        set1.add(10);

        Set<Integer> set2=new HashSet<>();
        set2.add(30);
        set2.add(40);
        set2.addAll(set1);
        System.out.println(set2);

        System.out.println(set2.remove(30));
        System.out.println(set2);

        System.out.println("contains: "+set1.contains(10));
        System.out.println("size of set :"+set1.size());
        System.out.println("containAll :"+set1.containsAll(set2));
        System.out.println("isEmpty :"+set1.size());

        System.out.println(set1);
        Set<Integer> set3=new HashSet<>(set1);
        set3.removeAll(set1);
        System.out.println(set3);

        Iterator<Integer> it=set2.iterator();
        while (it.hasNext()){
            System.out.println(it.next());
        }

        Object arr[]=set2.toArray();
        System.out.println(Arrays.toString(arr));

        Set<Integer> set4=new HashSet<>(set2);
        System.out.println(set4);
        set4.removeIf(n-> n>30);
        System.out.println(set4);
        set4.stream().forEach(System.out::println);
        set4.clear();
        System.out.println(set4);

    }
}
