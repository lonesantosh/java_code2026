package string;

public class RemoveSpecialCharacters {
    static void main(String[] args) {
        String str = "Java@123# is$ a% programming& language!";
       String result=str.replaceAll("[^a-zA-Z0-9\s]","");
        System.out.println(result);
    }
}
