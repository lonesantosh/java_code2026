package basic;

public class FactorsOfNumber {
    static void main(String[] args) {

        int num = 15;
        System.out.println("Factors of " + num + " are:");
        for (int i=1;i<=num;i++){
            if (num % i==0){
                System.out.print(i+",");
            }
        }
    }
}
