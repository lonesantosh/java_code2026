package interfacee;

interface InterfaceDemo{

// we can declare abstract, default,static and private method
    void display();
    default void show(){
        System.out.println("Default method of Interface");
        print();//call static method
    }
    static  void print(){
        System.out.println("Static method automatically run....");
    }
    private void message(){
        System.out.println("Private method of the Interface");
    }
}
class MyClass implements InterfaceDemo{
//abstract method needs to be implemented and optional to implement default()
//We cannot implement or override static & private methods in implementing class.

    @Override
    public void display() {
        System.out.println("abstract method implemented");
    }

    @Override
    public void show() {
        InterfaceDemo.super.show();
    }
}

public class InterfaceMethods {
    static void main(String[] args) {

        MyClass obj= new MyClass();
        obj.display();
        obj.show();
        InterfaceDemo.print();//No need to call static method it automatically run
// static method call using InterfaceName & ClassName
    }
}
