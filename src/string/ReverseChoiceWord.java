package string;

public class ReverseChoiceWord {
    static void main(String[] args) {

        String str="Welcome in Java SpringBoot Application";
        String words[]=str.split(" ");

        for (int i=0;i< words.length;i++){
            if (words[i].equals("Java")){
                words[i]=new StringBuilder(words[i]).reverse().toString();
            }
        }
        String result=String.join(" ",words);
        System.out.println(result);
    }
}
