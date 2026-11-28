package string;

public class PalindromeStringUsingSB {
    static void main(String[] args) {

        String str="Level";
        str=str.toLowerCase();
        StringBuilder sb = new StringBuilder();

        for (int i=str.length()-1;i>=0;i--){
            sb.append(str.charAt(i));
        }
        System.out.println(sb);
        if (str.equals(sb.toString()))
            System.out.println("Palindrome String");
        else
            System.out.println("Not a palindrome string");
    }
}
