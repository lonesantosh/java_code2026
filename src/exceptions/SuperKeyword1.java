package exceptions;

class StudentData {

    String name;
    int age;

    public StudentData(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class College extends StudentData {

    int code;

    public College(String name, int age, int code) {
        super(name, age);
        this.code = code;
    }
}
public class SuperKeyword1 {
    static void main(String[] args) {
        College cg = new College("Santosh", 45, 431712);
        System.out.println(cg.name + " " + cg.age + " " + cg.code);
    }
}
