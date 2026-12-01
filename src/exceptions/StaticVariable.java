package exceptions;


class StaticDemo{

    static int age=12;//static variable
    String name="lone";//Instance variable


    static int mobNo=86054774;
    // this static variable can access directly by d1.mobNo & using className.mobNo as well

    public StaticDemo(String name,int age) {
        this.name=name;
        this.age=age;
    }

    //in static method access static variable directly but not instance variable
    public static void getData() {
        System.out.println("Static method data...");
        //System.out.println("Name :- "+name); can't access non static variable in static method
        System.out.println("Age :-"+age+" mobile no "+mobNo);
    }
    //in non static method we can both static & non static variable
    public void display() {

        System.out.println("non static method data..");
        System.out.println("Name.."+name);
        System.out.println("Age .."+age);
    }
}
public class StaticVariable {
    static void main(String[] args) {
        StaticDemo d=new StaticDemo("lone",27);
        StaticDemo d1=new StaticDemo("Rahul",35);
        d.display();
        d1.display();
        d1.getData();//we can call static method using class obj  & by className as well
        StaticDemo.getData();
        System.out.println("using obj call to get Mobile no :- "+d1.mobNo);
        System.out.println("using class name :-"+StaticDemo.mobNo);
    }
}
