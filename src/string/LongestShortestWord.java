package string;

public class LongestShortestWord {
    static void main(String[] args) {
        String str = "Java is a powerful programming language";
        String words[]=str.split(" ");

        String longest=words[0];
        String shortest=words[0];

        for (String data:words){
            if (data.length()> longest.length()){
                longest=data;
            }
            if (data.length()< shortest.length()){
                shortest=data;
            }
        }
        System.out.println("Longest word: "+longest);
        System.out.println("Shortest word: "+shortest);
    }
}
