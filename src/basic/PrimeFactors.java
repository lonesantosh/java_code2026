package basic;

public class PrimeFactors {
    static void main(String[] args) {
  //Prime factors are the prime numbers that multiply together to give the original number.

        int num = 12;
        System.out.println("Prime factors of " + num + ":");

        for (int i=2;i<=num;i++){
            while (num %i==0){
                System.out.print(i+" ");
                num=num/i;
            }
        }
    }
}
