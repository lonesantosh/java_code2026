package arrayss;

public class EvenOddCount {
    static void main() {
        int[] arr = {10, 15, 20, 25, 30, 35,22,13,77};

        int evenCount=0;
        int oddCount=0;

        for (int num:arr){
            if (num%2==0){
                evenCount++;
            }else {
                oddCount++;
            }
        }
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);

    }
}
