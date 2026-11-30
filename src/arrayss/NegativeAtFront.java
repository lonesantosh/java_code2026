package arrayss;

import java.util.Arrays;

public class NegativeAtFront {
    static void main(String[] args) {
        int arr[] = {1, -2, 15,-23,3, -4, 5, -6};
        int index=0;

        for (int i=0;i< arr.length;i++){
            if (arr[i]<0){
                int temp=arr[i];
                arr[i]=arr[index];
                arr[index]=temp;

                index++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
