package basic;

public class SumOfDigits {
    static void main(String[] args) {

        int num=12345;
        int sum=0;

        while (num>0){

            int rem= num%10;
            sum= sum + rem;
            num=num/10;
        }
        System.out.println("Sum of given number is: "+sum);

        int num1=455;
        int res=0;
        for(; num1>0; num1=num1/10){
            res+= num1 % 10;
        }
        System.out.println("sum is "+res);
    }
}
