package exceptions;

class ParentClass{

    public void show() throws Exception{
        System.out.println("parent class show method");
    }
}
class ChildClass extends ParentClass{
    @Override
    public void show() throws Exception {
        System.out.println("child class show method");
    }
}
public class Exception3 {
    static void main(String[] args) {
        double x=1.0/0.0;
        ChildClass c=new ChildClass();
        try {
            c.show();
        }catch (Exception e) {
            e.getMessage();
        }
    }
}
