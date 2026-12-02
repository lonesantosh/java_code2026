package exceptions;

class ExceptionDemo{

    public void display() throws Exception{
        // we create object of this class and trying to call display method
        System.out.println("run from display method");
        throw new Exception("Something went wrong");//forcefully create an Exception
    }
}
public class Exception2 {
    static void main(String[] args) {

        ExceptionDemo e=new ExceptionDemo();
        try {
            e.display();}
        catch (Exception ex) {
            System.out.println("Unhandled exception "+ex.getMessage());
        }
    }
}
