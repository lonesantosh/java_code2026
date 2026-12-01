package basic;

class PClass{
    void add(int x) {
        System.out.println("from parent class");
        System.out.println("Value of x = "+x);
    }
}
class ChildClass extends PClass{

    void add(int x) {
        System.out.println("Value from child class ");
        System.out.println("value of x: "+x);
    }
}
public class MethodOverriding {
    static void main(String[] args) {

            ChildClass cd=new ChildClass();
            cd.add(142);
//same method name, same return type, same param type and list
// when we work with Override method that time PClass method is replaced by child class method
// and output will be from child class method
    }
}
