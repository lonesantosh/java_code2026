package basic;

public class NeonNumber {
    static void main(String[] args) {
//number where the sum of the digits of its square is equal to the original number.
 //9^2=81  1+8=9
        int num = 9;
        int square = num * num;
        int sum = 0;

        while (square>0){
            int rem=square % 10;
            sum=sum+rem;
            square=square/10;
        }
        if (sum==num)
            System.out.println(num + " is Neon Number");
        else
            System.out.println(num + " is Not Neon Number");
    }
}
