package exceptions;

public class Exception4 {
    public static int test() {
        try {
            return 1;
        }catch (Exception e) {
            System.out.println("from catch block");
        }
        finally {
            return 2;
        }
    }
    static void main(String[] args) {
        System.out.println(test());
// 2 output try block executed successfully there is no exception that why finally block executed
    }
}
