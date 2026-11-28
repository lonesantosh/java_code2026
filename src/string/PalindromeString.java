package string;

public class PalindromeString {
    static void main() {
        String str="Madam".toLowerCase();
        //int num=121;
      //  String str=String.valueOf(num);
        boolean isPalindrome=true;

        for(int i=0;i<str.length()/2;i++){
            if (str.charAt(i) !=str.charAt(str.length()-1-i)){
                isPalindrome=false;
                break;
            }
        }
if (isPalindrome)
    System.out.println("Palindrome string");
else
    System.out.println("Not a palindrome string");
    }
}
