package basic;

public class TernaryOperator {
    static void main(String[] args) {
        int max=43,min=30;
        int res=(max>min)?max:min;
        System.out.println("Max number"+res);

        int miniNum=(max<min)?min:max;
        System.out.println("Lowest number is "+miniNum);

        String res1=(max%2==0)?"Even":"Odd";
        System.out.println(res1);

        String res3=(max>0)?"Positive":"Negative";
        System.out.println(res3);

        int age=17;
        String res4=(age>18)?"Eligible for voting":"Not Eligible";
        System.out.println(res4);

        char ch='e';
        String res5=(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')?"Vowels":"consonant";
        System.out.println(res5);

        String uName="admin",pwd="123";
        String login=(uName.equals("admin")&&pwd.equals("123"))?"Login sucessful":"Login failed";
        System.out.println(login);

        int marks=45;
        String grade=(marks>=90)?"A":(marks>=80)?"B":(marks>=70)?"C":"D";
        System.out.println(grade);
    }
}
