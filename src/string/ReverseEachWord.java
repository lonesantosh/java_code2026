package string;

public class ReverseEachWord {
    static void main(String[] args) {

        String str = "welcome to java";
        String words[]=str.split(" ");
        String result="";

        for (String data:words){
          String rev="";
          for (int i= data.length()-1;i>=0;i--){
              rev=rev+data.charAt(i);
          }
          result=result+rev+" ";
        }
        System.out.println(result);
    }
}
