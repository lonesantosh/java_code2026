package arrayss;

public class RotateArrayByPositions {
    static void main(String[] args) {
        int arr[]= {1,2,3,4,5,6};
        int positions=2;// consider it from end to rotate

        int rotate[]=new int[arr.length];

        for(int i=0;i<arr.length;i++) {
            int newPos=(i+positions)%arr.length;
            rotate[newPos]=arr[i];
        }
        System.out.println("Rotated array");
        for(int num:rotate) {
            System.out.print(num+" ");
        }

    }
}
