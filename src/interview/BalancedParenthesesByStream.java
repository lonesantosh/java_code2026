package interview;

public class BalancedParenthesesByStream {
    static void main(String[] args) {
        String str = "(())()";

        int count=str.chars()
                .map(ch-> ch =='(' ?1: ch==')'?-1:0)
                .reduce(0,Integer::sum);
        System.out.println(count==0);
    }
}
