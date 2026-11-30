package arrayss;

import java.util.Arrays;

public class NearestMinAndMaxOfTarget {
    static void main(String[] args) {
        int arr[]= {8,6,16,7,11,33,5,22,44,29};
        int target=30;

        Arrays.sort(arr);
        System.out.println("sorted array :"+ Arrays.toString(arr));

        int nearestMin=Arrays.stream(arr)
                .filter(num-> num <target)
                .max()
                .orElseThrow();

        int nearestMax=Arrays.stream(arr)
                .filter(num-> num > target)
                .min()
                .orElseThrow();

        System.out.println("Nearest max number is :"+nearestMax);
        System.out.println("Nearest min number is :"+nearestMin);
    }
}
