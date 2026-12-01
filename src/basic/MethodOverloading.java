package basic;

class ParentClassInfo{

    int x;
    void add(int x) {
        System.out.println("parent class data");
        System.out.println("value of x "+x);
    }
}
class ChClassData extends ParentClassInfo{
    int y;
    void add(int x, int y) {
        System.out.println("child class data");
        System.out.println("value of x "+x);
        System.out.println("value of y "+y);
    }
}
public class MethodOverloading {
    static void main(String[] args) {
        ChClassData get=new ChClassData();


        get.add(14, 67);
        get.add(12);
    }
}
