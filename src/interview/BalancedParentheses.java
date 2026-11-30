package interview;

public class BalancedParentheses {
    static void main(String[] args) {

        String str = "(())()";
        int count=0;
        boolean balanced=true;

        for (char ch:str.toCharArray()){
            if (ch=='('){
                count++;
            }else if(ch==')'){
                count--;
            }
            if (count<0){
                balanced=false;
                break;
            }
        }
        if (count !=0){
            balanced=false;
        }
        System.out.println(balanced);
    }
}
