package basic;

class Addition{

    int add(int x,int y) {
        return x+y;
    }

    int mul(int x,int y) {
        return x*y;
    }
}
public class AdditionDemo {

    static void main(String[] args) {
        Addition ad=new Addition();
        System.out.println(ad.add(12, 16));
        System.out.println(	ad.mul(12, 5));
    }
}
