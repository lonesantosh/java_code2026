package string;

public class StringCommaSpace {
    static void main(String[] args) {
        String str="xy,abc hyf";

        long count=str.chars()
                .filter(ch-> ch!=' ' && ch !=',')
                .count();
        System.out.println(count);
    }
}
