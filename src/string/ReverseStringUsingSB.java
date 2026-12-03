package string;

public class ReverseStringUsingSB {
    static void main() {
        String str="Lone  Hello world Santosh";

        StringBuilder res= new StringBuilder();

        for(int i=str.length()-1;i>=0;i--){
            res.append(str.charAt(i));
        }
        System.out.println(res);
    }
}
