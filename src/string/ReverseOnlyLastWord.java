package string;

public class ReverseOnlyLastWord {
    static void main(String[] args) {
        String str="welcome in java world";

        String words[]=str.split(" ");
        String lastWord=words[words.length-1];

        String rev= new StringBuilder(lastWord).reverse().toString();

        words[words.length-1]=rev;

        String result=String.join(" ", words);
        System.out.println(result);
    }
}
