package string;

public class ReverseString {

    static void main() {
        String str="Lone Santosh";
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
