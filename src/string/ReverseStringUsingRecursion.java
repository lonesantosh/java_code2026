package string;
public class ReverseStringUsingRecursion {

    public static String reverse(String str){
        if(str.isEmpty() || str==null){
            return str;
        }
        return reverse(str.substring(1))+str.charAt(0);
    }

    static void main() {
        String str="Lone Santosh Nanded Maharashtra";
        System.out.println(reverse(str));
    }

}
