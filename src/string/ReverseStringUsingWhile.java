package string;

public class ReverseStringUsingWhile {
    static void main() {
        String str="Hello Atish";
        String rev="";
        int i=str.length()-1;

        while(i>=0){
            rev=rev+str.charAt(i);
            i--;
        }
        System.out.println(rev);
    }
}
