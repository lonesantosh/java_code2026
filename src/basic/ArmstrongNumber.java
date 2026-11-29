package basic;

public class ArmstrongNumber {
    static void main(String[] args) {

        int num=153;
        int original=num;
        int sum=0;

        int digit=String.valueOf(num).length();

        while(num>0){
            int rem=num %10;
            sum=sum+ (int)Math.pow(rem,digit);
            num=num/10;
        }

        if (sum==original)
            System.out.println(original+" is Armstrong number");
        else
            System.out.println(original+" is not a Armstrong number");
    }
}
