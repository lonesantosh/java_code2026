package interview;

public class RomanNumberIntoNumber {
    public static int romanToInt(String s) {

        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int current = value(s.charAt(i));
            // if next value is greater, subtract current
            if (i + 1 < s.length() && current < value(s.charAt(i + 1))) {
                sum -= current;
            } else {
                sum += current;
            }
        }
        return sum;
    }
    private static int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            default: return 0;
        }
    }
    static void main(String[] args) {
        String[] roman = {"XV", "X", "VI", "XX","II"};

        for (String r : roman) {
            int result = romanToInt(r);
            System.out.println(r + " -> " + result);
        }
    }
}
