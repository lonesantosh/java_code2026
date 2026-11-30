package basic;

public class StrongNumber {
    static void main(String[] args) {
 //number whose sum of the factorials of its individual digits is equal to the original number.
       // 1!+4!+5! =1 + 24+ 120=145
        int num = 145;
        int temp = num;
        int sum = 0;

        while (num>0){
            int rem=num%10;
            int fact=1;
            for (int i=1;i<=rem;i++){
                fact=fact*i;
            }
            sum=sum+fact;
            num=num/10;
        }
        if (sum==temp)
            System.out.println(temp + " is Strong Number");
        else
            System.out.println(temp + " is Not Strong Number");
    }
}
