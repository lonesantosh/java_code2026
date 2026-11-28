package interview;

public class EvenOdd {
    static void main(String[] args) {

        int number=14;

        if ((number & 1)==0)
            System.out.println("Even");
        else
            System.out.println("Odd");

        int num=23;

        if ((num /2)==0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}
