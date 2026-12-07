package string;

public class VowelsConsonants {
    static void main(String[] args) {

        String str="Lone Santosh";

        StringBuilder vowel= new StringBuilder();
        StringBuilder conso=new StringBuilder();

        for (char ch1: str.toCharArray()){
            if ("aeiou".indexOf(ch1) != -1){
                vowel.append(ch1);
            } else if (Character.isLetter(ch1)) {
                conso.append(ch1);
            }
        }
        System.out.println("Vowels: "+vowel+" "+vowel.length());
        System.out.println("Consonants: "+conso+" "+conso.length());

        int vowels=0;
        int consonants=0;
        str=str.toLowerCase();

        for (char ch:str.toCharArray()){

            if ("aeiou".indexOf(ch) != -1){
                vowels++;
            } else if (Character.isLetter(ch)) {
                consonants++;
            }
        }
        System.out.println("Vowels: "+vowels);
        System.out.println("Consonants: "+consonants);


    }
}
