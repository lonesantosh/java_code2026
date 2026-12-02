package exceptions;

import java.util.Scanner;

public class TryBlock {
    static void main(String[] args) {
        int age;
        Scanner s = new Scanner(System.in);
        System.out.println("enter number only ");

        try {
            try {
                age = s.nextInt();
                System.out.println("welcome in inner try block = " + age);

            }
            //when exception occured this catch block catch exception so outer catch block not worked
            catch (Exception e) {
                System.out.println("inner catch block");
            }

            finally {
                System.out.println("inside try block finally block is executed");
            }
        }

        catch (Exception e) {
            System.out.println("outer Exception block");
        } finally {
            System.out.println("outer finally block exceuted");
        }
    }
}
