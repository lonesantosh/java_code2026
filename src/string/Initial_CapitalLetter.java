package string;

public class Initial_CapitalLetter {
    static void main() {
        String str = "lone santosh digambar";

        String words[] = str.split(" ");

        for (int i = 0; i < words.length; i++) {
            words[i] = words[i].substring(0, 1).toUpperCase() + words[i].substring(1);
        }

        String result = String.join(" ", words);

        System.out.println(result);
    }
}
