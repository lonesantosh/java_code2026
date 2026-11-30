package arrayss;

public class PairProductOfElement {
    static void main(String[] args) {

        int arr[] = {2, 4, 5, 6, 3, 8};
        int target = 24;
        for (int i=0;i< arr.length;i++){
            for (int j=i;j< arr.length;j++){
                if (arr[i] * arr[j]==target){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}
