package exceptions;

public class Exception1 {
    static void main(String[] args) {

        try {
            return;
            //catch block not executed directly finally block executed
            //int s=10/0;//exception occurs catch block execute
        }catch(Exception e)
        {
            System.out.println("catch block...");
        }
        finally {
            System.out.println("finally block...");
        }
    }
}
