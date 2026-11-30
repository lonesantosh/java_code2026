package interview;

public class NextPrimeNumber {
    static void main(String[] args) {

        int num = 11;
        int next = num + 1;
        while (true){
            boolean isPrime=true;
            for (int i=2;i<=Math.sqrt(next);i++){
                if (next %i==0){
                    isPrime=false;
                    break;
                }
            }
            if (next >1 && isPrime) {
                break;
            }
            next++;
        }
        System.out.println("Next prime = " + next);
    }
}
