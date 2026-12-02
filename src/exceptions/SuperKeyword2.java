package exceptions;

class Student {

    String name;
    int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student Name " + name + " Student age " + age;
    }
}

public class SuperKeyword2 {
    static void main(String[] args) {
        Student st = new Student("Santosh", 27);
        Student st1 = new Student("Atish", 5);
        System.out.println(st);
        System.out.println(st1);
        System.out.println(st1 == st);
    }
}
