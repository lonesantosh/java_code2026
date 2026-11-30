package arrayss;

public class MinMaxElement {
    static void main(String[] args) {
        int[] arr = {10, 5, 25, 43, 18,11};

        int max=arr[0];
        int min=arr[0];

        for (int i=0;i< arr.length;i++){
            if (arr[i]>max){
                max=arr[i];
            }
            if (arr[i]<min) {
                min=arr[i];
            }
        }
        System.out.println(max+" "+min);
    }
}
