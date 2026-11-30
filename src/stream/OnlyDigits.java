package stream;

public class OnlyDigits {
    static void main(String[] args) {
        String str = "123456";
boolean result= !str.isEmpty() && str.chars().allMatch(Character::isDigit);

        System.out.println(result?"String contains only digits":"String does not contains only digit");

    }
}
