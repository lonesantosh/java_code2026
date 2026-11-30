package interview;

public class ConvertUppercase {
    static void main(String[] args) {
//convert lowercase to upper case without using in-build method
        String str = "welcome in java";
        StringBuilder result= new StringBuilder();

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if (ch >='a' && ch <='z'){
                ch=(char) (ch-32);
            }
            result.append(ch);
        }
        System.out.println(result);
    }
}
