package exceptions;

import java.security.SecureRandom;
import java.util.Scanner;

public class GenerateCatchaCode {

    private static final String characterData = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom random=new SecureRandom();

    public static String generateCaptcha(int length) {

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<length;i++) {
            int index=random.nextInt(characterData.length());
            sb.append(characterData.charAt(index));
        }
        return sb.toString();
    }
    static void main(String[] args) {

        String sb=generateCaptcha(6);
        System.out.println("your captch code is : "+sb);
        Scanner s=new Scanner(System.in);
        System.out.println("Enter captcha");
        String validate=s.nextLine();

        if(validate.equals(sb)) {
            System.out.println("valid captcha");
        }else
        {
            System.out.println("Invalid captch");
        }
    }

}
