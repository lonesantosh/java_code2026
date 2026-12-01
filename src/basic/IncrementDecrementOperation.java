package basic;

public class IncrementDecrementOperation {
    static void main(String[] args) {
        int max=22, min=10;
        int res=(max>min)?max:min;
        System.out.println(res);

        int i=15;
        int y=++i;//1st incement by 1=1+15=16 copied 16 into x
        int x=i++;//direct 15 copied
        // x=10  x+=7 --x=10+7=17
        int p=15;
        int n=--p;// 1st decrement by 1 then copied 15-1=14
        int m=p--;//direct copied i value into m

        int age=17;
        if(age>18)  //17>18   16<18= > greater value AND < less value
            System.out.println("Eligible for voting");
        else
            System.out.println("Not eligible");

        System.out.println("x "+x);
        System.out.println("y "+y);
        System.out.println("m "+m);
        System.out.println("n "+n);
    }
}
