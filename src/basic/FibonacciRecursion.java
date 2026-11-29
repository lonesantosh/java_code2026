package basic;

public class FibonacciRecursion {

    public static int fibonacci(int num){
        if (num<=1)
            return num;
        return fibonacci(num-1)+fibonacci(num-2);
    }
    static void main(String[] args) {

        int num=10;
        for (int i=0;i<num;i++){
            System.out.print(fibonacci(i)+" ");
        }
    }
}
