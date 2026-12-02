package interfacee;

interface ITest{
    public abstract int compareTo(int x, int y);
}

class Greater implements ITest{

    @Override
    public int compareTo(int x, int y) {
        if(x>y)
            return x;
        else
            return y;
    }
}

class Smaller implements ITest{
    @Override
    public int compareTo(int x, int y) {

        if(x<y)
            return y;
        else
            return x;
    }
}
public class Interface1 {
    static void main(String[] args) {

        //ITest it=new ITest(); Interface can not be instantiated
        Smaller s=new Smaller();
        System.out.println(s.compareTo(14, 18));
        Greater gt=new Greater();
        System.out.println(gt.compareTo(35, 27));

        ITest it1=new Smaller();// we can create obj like that
        ITest it2=new Greater();
        System.out.println("smaller value "+it1.compareTo(44, 46));
        System.out.println("Greater value "+it2.compareTo(77, 55));
    }

}
