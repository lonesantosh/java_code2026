package exceptions;


class ParentHide
{
    static void add(int x) {

        System.out.println("Parent hiding");
        System.out.println("Value of x "+x);
    }
}
class ChildHide extends ParentHide
{

    static void add(int x) {

        System.out.println("Child hiding");
        System.out.println("Value of x "+x);
    }
}
public class MethodHiding {
    static void main(String[] args) {
//ParentHide.add(5566); we can call this parent method it works but we want hiding so call child class add()
        ChildHide.add(145);
    }
}
