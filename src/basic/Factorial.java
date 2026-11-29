package basic;

public class Factorial {
    static  int factorial(int num){
        if (num==0 || num==1){
            return 1;}
        return num * factorial(num-1);
    }
    static void main(String[] args) {

        int num=5;
        int fact=1;
        System.out.println(factorial(num));
        for (int i=1;i<=num;i++){
            fact=fact*i;
        }
        System.out.println("Factorial of "+num+" is: "+fact);
    }
}
