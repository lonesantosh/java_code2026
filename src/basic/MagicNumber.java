package basic;

public class MagicNumber {
    static void main(String[] args) {
 //number whose digits are repeatedly added until a single digit is obtained.
 // If the final single digit is 1, it is a Magic Number.
    /* 1729  =1+7+2+9=19
    19=1+9=10
     10=1+0=1
     */
        int num = 1729;
        int temp = num;

        while (temp >9){
            int sum=0;
            while (temp >0){
                int rem=temp %10;
                sum=sum+rem;
                temp=temp/10;
            }
            temp=sum;
        }
        if (temp == 1)
            System.out.println(num + " is a Magic Number");
        else
            System.out.println(num + " is not a Magic Number");
    }
}
