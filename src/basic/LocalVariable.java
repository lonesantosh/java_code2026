package basic;

class Display{

    static int a=10;
    int b=20;

    static void add() {
        int c=30;//Local variable
        a++;
        //b++; non static variable can't access in static method
        System.out.println("static method add() ");
        System.out.println("Value of a : "+a);
        //System.out.println("Value of b: "+b);
        System.out.println("value of c: "+c);
    }

    public void display() {

        int d=40;
        a++;
        b++;
        System.out.println("non static methods access all types of variables");
        System.out.println("Value of a: "+a);
        System.out.println("value of b: "+b);
        System.out.println("value of d: "+d);
    }
}
public class LocalVariable {
    static void main(String[] args) {
        Display  d1=new Display();
        Display  d2=new Display();

        Display.add();
        d1.display();
        d1.add();
    }
}
