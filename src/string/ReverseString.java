package string;

public class ReverseString {

    static void main() {
// All approach reverse string from Right to left with all words
        String str="Lone Santosh Hello"; //olleH hsotnaS enoL
        String reverse= new StringBuilder(str)
                .reverse().toString();
        System.out.println(reverse);

        String result=" ";
        for (int i=str.length()-1;i>=0;i--){
            result=result+str.charAt(i);
           }
        System.out.println(result);
    }
}
