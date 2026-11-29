package basic;

public class FibonacciTargetNumber {
    static void main(String[] args) {

        int num=8;

        int num1=0;
        int num2=1;

        if (num == 0) {
            System.out.println(num1);
        }else {
            for (int i=2;i<=num;i++){
                int num3=num1+num2;
                num1=num2;
                num2=num3;
            }
            System.out.println("Nth fibonacci number "+num2);
            //0 1 1 2 3 5 8 13 21 34
        }
    }
}
