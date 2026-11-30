package string;

public class SubsequenceString {
    static void main(String[] args) {
        String str1 = "abc";
        String str2 = "aebdc";

        int i=0;
        int j=0;
        while (i<str1.length() && j<str2.length()){
            if (str1.charAt(i)==str2.charAt(j)){
                i++;
            }
            j++;
        }

        if (i==str1.length())
            System.out.println("String is a subsequence");
        else
            System.out.println("String is not a subsequence");
    }
}
