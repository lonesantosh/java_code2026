package arrayss;

public class EvenOdd {
    static void main(String[] args) {

        int arr[]={10,15,3,7,11,32,44};

        for (int num:arr){
            if (num%2==0)
                System.out.print(num+" ");
          }

        System.out.println();

        for (int num:arr){
            if (num % 2 !=0){
                System.out.print(num+" ");
            }
        }

    }
}
