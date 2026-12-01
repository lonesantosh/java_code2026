package interview;

public class HashCodeAndEqualsMethod {
    static void main(String[] args) {
        Employee e1=new Employee();
        e1.setId(1);
        e1.setName("lone");

        Employee e2=new Employee();
        e2.setId(1);
        e2.setName("lone");

        System.out.println("shallow compare "+(e1==e2));//false because it compares object M/M
        System.out.println("Deep compare :"+(e1.equals(e2)));//true it compare content of the object
    }
}
