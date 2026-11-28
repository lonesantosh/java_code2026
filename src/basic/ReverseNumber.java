package basic;

public class ReverseNumber {
    static void main() {

        int num=1234;
        int rev=0;

        while (num>0){
            int rem=num%10;
            rev=rev * 10+rem;
            num=num/10;
        }
        System.out.println(rev);

        System.out.println("Reverse number suing StringBuilder");

        int number=6789;
        String str=String.valueOf(number);
       // String result=new StringBuilder(str).reverse().toString();
        //System.out.println(result);
    StringBuilder sb=new StringBuilder();
    for (int i=str.length()-1;i>=0;i--){
        sb.append(str.charAt(i));
    }
        System.out.println(number +" Reverse number is "+sb);
    }
}
