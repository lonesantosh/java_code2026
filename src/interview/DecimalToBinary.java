package interview;

public class DecimalToBinary {

    static void main(String[] args) {

        int num=11;
        int original=num;

        String binary="";

        while (num>0){
            int rem= num%2;
            binary=rem+binary;
            num=num/2;
        }

        System.out.println("Binary of "+original+ " is "+binary);

        System.out.println("using in built method");
        int number=11;
        String result=Integer.toBinaryString(number);
        System.out.println("Binary "+result);
    }
}
