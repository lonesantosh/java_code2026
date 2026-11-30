package arrayss;

import java.util.Arrays;

public class MoveAllZeroToEnd {
    static void main(String[] args) {
        int arr[] = {0, 1, 0, 3, 0,17,0,5,12};
        int index=0;

        for (int i=0;i< arr.length;i++){
            if (arr[i] !=0){
                int temp=arr[index];
                arr[index]=arr[i];
                 arr[i]=temp;
                 index++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
