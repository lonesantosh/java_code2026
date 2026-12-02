package string;

public class StringDemo {
    static void main(String[] args) {

        System.out.println('R'+'a'+'v'+'i'); //sum of ascii value that is 402
        System.out.println("R"+"a"+"v"+"i"); //Ravi

        Integer I1=200;
        Integer I2=200;
        System.out.println(I1==I2);// when values greater than +128 result is false
        System.out.println(I1.equals(I2)); // output true when values lies between -127 to +128 -->true

        int x=5;
        x=++x;
        System.out.println(x);
        System.out.println("test"+1+2); //test12
        System.out.println(1+2+"test"); //3test

        String p1="a"+"b"+"c";
        System.out.println(p1);//abc
        String p2="abc";
        System.out.println(p1==p2);// true

        String d3="c";
        String d4="a"+"b"+d3;// s4 created in Heap not in String Constant Pool
        System.out.println(d4);//abc
        System.out.println(p2==d4);

        String s1="java";
        String s2="java";
        String s3=new String("java");
        String s4=new String("java");
        System.out.println(s1==s2);//true
        System.out.println(s2==s3);//false
        System.out.println(s3==s4);//false

        String t="Hello";
        t="World";
        System.out.println(t);//World

        String h1="Lone";
        StringBuilder h2=new StringBuilder("Lone");
        //System.out.println(h1==h2);//Compilation error we cannot compare == with StringBuilder
        System.out.println(h1.equals(h2));// false
        System.out.println(h1.equals(h2.toString()));// true it checks content

        StringBuffer sb=new StringBuffer("Sangharsh");
        System.out.println(sb);
        StringBuffer sb1=sb;

        sb.append("Nanded");
        System.out.println(sb1==sb);
        System.out.println(sb);//SangharshNanded

        char ch1[]= {'A','B','C'};
        String str=new String(ch1);
        System.out.println(str);

        String name="Santosh";
        char ch[]=name.toCharArray();

        for(char chars:ch) {
            System.out.print(" "+chars);
        }
    }
}
