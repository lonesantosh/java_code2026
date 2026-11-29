package stream;

public class ArmstrongNumber {
    static void main(String[] args) {

        int num=1533;

        int digit=String.valueOf(num).length();

        int sum=String.valueOf(num)
                .chars()
                .map(ch-> ch - '0')
                .map(rem -> (int)Math.pow(rem,digit))
                .sum();
        if (sum==num)
            System.out.println(num+" is a Armstrong number");
        else
            System.out.println(num+"  is not a Armstrong number");
    }
}
