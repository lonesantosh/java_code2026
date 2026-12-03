package string;

public class StringAlphanumeric {
    static void main(String[] args) {
        String str="xy#@$,abc1234 hyf;";
        System.out.println("Remove all alphanumeric and comma");
        String result=str.replaceAll("[^a-zA-z]"," ");
        System.out.println(result);

        long count=str.chars()
                .filter(ch-> ch!=' ' && ch !=',')
                .count();
        System.out.println(count);
    }
}
