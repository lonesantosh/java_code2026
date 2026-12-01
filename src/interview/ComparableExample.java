package interview;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student>{

    String name;
    int rollNo;

    public Student(String name, int rollNo) {
        this.name=name;
        this.rollNo=rollNo;
    }
    public int compareTo(Student add) {
        return this.name.compareTo(add.name);
        //return this.rollNo-std.rollNo;
    }
}
public class ComparableExample {
    static void main(String[] args) {
        List<Student > list=new ArrayList<Student>();
        list.add(new Student("santosh",12));
        list.add(new Student("ravi",4));
        list.add(new Student("Jitesh", 34));
        list.add(new Student("Atish", 66));

        Collections.sort(list);

        for(Student data:list) {
            System.out.println(data.name+" "+data.rollNo);
        }
    }
}
