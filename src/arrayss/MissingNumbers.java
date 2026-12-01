package arrayss;

public class MissingNumbers {
    static void main(String[] args) {

        System.out.println("Missing numbers from array");
        int arr[] = {1, 2, 4, 6, 4,8, 10};
        int max=10;
        for (int i=1;i<=max;i++){
        boolean found=false;
        for (int j=0;j< arr.length;j++){
            if (arr[j]==i){
                found=true;
                break;
            }
        }
        if (!found){
            System.out.print(i+" ");
        }
        }

    }
}
