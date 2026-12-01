package exceptions;

import java.util.Scanner;

public class GenerateOTP {
    static void main(String[] args) {
        int otp=(int)(Math.random()*1000000);

        System.out.printf("your otp is %06d%n",otp);
        Scanner s=new Scanner(System.in);

        System.out.println("enter OTP");
        int validateOTP=s.nextInt();

        if(otp==validateOTP) {
            System.out.println("OTP is correct");
        }else
        {
            System.out.println("Invalid OTP");
        }
    }
}
