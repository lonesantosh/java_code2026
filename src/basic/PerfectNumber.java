package basic;

public class PerfectNumber {
    static void main(String[] args) {

 //A perfect number is a positive integer that is equal to the sum of its proper divisors, excluding the number itself.
        int num=28;
        int sum=0;

        for (int i=1;i<=num/2;i++){
            if (num % i==0){
                sum=sum+i;
            }
        }
        if (sum==num && num>0)
            System.out.println(num + " is a perfect number");
        else
            System.out.println(num + " is not a perfect number");
    }
}
