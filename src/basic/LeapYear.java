package basic;

import java.util.Scanner;

public class LeapYear {
    static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter year");
        int year=s.nextInt();// 2000 2020 leap years

        if((year%400==0) ||(year%4==0 && year%100 !=0)) {
            System.out.println("Leap year");
        }else
        {
            System.out.println("Not a leap year");
        }
    }
}
