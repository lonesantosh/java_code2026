package basic;

public class SumNaturalNumbers {
    static void main(String[] args) {

        int num=8;
        int sum=0;

        for (int i=1;i<=num;i++){
            sum=sum+i;
        }
        System.out.println(sum);

        int result=num *(num+1)/2;
        System.out.println("Some using formula "+result);
    }
}
