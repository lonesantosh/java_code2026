package arrayss;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class DuplicateElement {
    static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 2, 5, 3, 6,4};
        for (int i=0;i< arr.length;i++){
            for (int j=i+1;j< arr.length;j++){
                if (arr[i]==arr[j]){
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
        Set<Integer> set= new HashSet<>();
        Set<Integer> duplicate= Arrays.stream(arr)
                .boxed()
                .filter(num-> !set.add(num))
                .collect(Collectors.toSet());
        System.out.println(duplicate);

    }
}
