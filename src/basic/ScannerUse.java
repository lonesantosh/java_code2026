package basic;

import java.util.Scanner;

class Demo {
    int age;
    String name;
    int mobNo;

    void display() {
        System.out.println("age " + age);
        System.out.println("Name :" + name);
        System.out.println("Mobile No " + mobNo);
    }

}
public class ScannerUse {
    static void main(String[] args) {
// when we read int data and after that string then string data is skiped
        //use Integer.parseInt(s.nextLine()) to read int after string value
        Demo d = new Demo();
        Scanner s = new Scanner(System.in);
        System.out.println("Enter age..");
        d.age = s.nextInt();
        // d.age=Integer.parseInt(s.nextLine());
        System.out.println("Enter name..");
        d.name = s.nextLine();
        System.out.println("Enter mob no..");
        d.mobNo = s.nextInt();
        d.display();
    }
}
