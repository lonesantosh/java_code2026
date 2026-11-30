package arrayss;

public class PairSumFromArray {
    static void main(String[] args) {

        int arr[]= {2, 7, 4, 5, 9, 11, 3};
        int target=12;
        for (int i=0;i< arr.length;i++){
            for (int j=i;j< arr.length;j++){
                if (arr[i]+arr[j]==target){
                    System.out.println(arr[i]+" "+arr[j]);
                }
            }
        }
    }
}
