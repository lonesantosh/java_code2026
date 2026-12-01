package exceptions;


class ParentClass2 {
    int m = 41;

    public ParentClass2(int x, int y) {
        this(x);
        System.out.println("value of y from parent class " + y);
    }

    public ParentClass2(int x) {

        System.out.println("value of x= " + x+" M variable "+this.m);// access varaible using this
    }
}

class ChildClass2 extends ParentClass2 {
    public ChildClass2(int x, int y, int z, int k) {
        this(x, y, z);// call 3 param constructor
        System.out.println("k value from child class" + k);

    }

    public ChildClass2(int x, int y, int z) {
        super(x, y);// call parent class 2 param constructor
        System.out.println("value of z " + z);
        System.out.println("m value from parent class " + super.m);// access parent class variable using super
    }
}
public class ThisKeyword {
    static void main(String[] args) {
        ChildClass2 cmd = new ChildClass2(11, 22, 33, 44);
    }
}
