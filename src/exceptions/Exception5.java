package exceptions;

public class Exception5 {
    static void main(String[] args) {
//specific exception catch block executes first, then Exception
        try {
            String str = "Java";
            System.out.println(str.charAt(10));
        }
        catch (StringIndexOutOfBoundsException e) {
            System.out.println("String exception caught");
        }
        catch (Exception e) {
            System.out.println("General exception caught");
        }
    }
}
