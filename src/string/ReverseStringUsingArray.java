package string;

public class ReverseStringUsingArray {
    static void main() {

        String str="Welcome in Java Santosh";
        char[] chars=str.toCharArray();

        int left=0;
        int right =chars.length-1;

        while(left < right){
            char temp=chars[left];
            chars[left]=chars[right];
            chars[right]=temp;

            left++;
            right--;
        }
        System.out.println(chars);
    }
}
