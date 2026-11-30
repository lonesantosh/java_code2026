package basic;

public class AutomorphicNumber {
    static void main(String[] args) {
  //An Automorphic Number is a number whose square ends with the number itself.
   // 25^2= 625
        int num = 25;
        int square = num * num;
        int temp=num;
        boolean isAutomorphic=true;

        while (temp>0){
            if (temp %10 != square %10){
                isAutomorphic=false;
                break;
            }
            temp=temp/10;
            square=square/10;
        }

        if (isAutomorphic)
            System.out.println(num + " is Automorphic Number");
        else
            System.out.println(num + " is Not Automorphic Number");
    }
}
