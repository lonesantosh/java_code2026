package interview;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

record EmployeeData(
        int id,
        String name,
        long mobNo
){}
public class ComparatorExample {

    static void main(String[] args) {
        List<EmployeeData> emp= Arrays.asList
                (new EmployeeData(13,"Jitsh", 9021595010L),
                        new EmployeeData(19,"Rahul", 9860994798L),
                        new EmployeeData(23,"Digambar", 7741804511L),
                        new EmployeeData(33,"Atish", 7387808382L),
                        new EmployeeData(38,"Deepak", 4455667788L));

//		List<EmployeeData> emp=new ArrayList<EmployeeData>();
//				emp.add(new EmployeeData(11,"Jitsh", 41415566l));
//				emp.add(new EmployeeData(22,"Rahul", 465656565l));
//				emp.add(new EmployeeData(33,"Digambar", 1778787995zl));
//				emp.add(new EmployeeData(44,"Atish", 7788998899zl));
//
        System.out.println("Sort by id in Ascending order");
        emp.stream()
                .sorted((e1,e2)-> e1.id() - e2.id())
                .forEach(num-> System.out.println(num.id()+" "+num.name()+" "+num.mobNo()));

        System.out.println("Sort id in reverser order");
        emp.stream()
                .sorted((m1,m2)-> m2.id()- m1.id())
                .forEach(data-> System.out.println(data.id()+" "+data.name()+" "+data.mobNo()));

        System.out.println("Sort by name");
        emp.stream()
                .sorted((n1,n2)-> n1.name().compareTo(n2.name()))
                .forEach(m-> System.out.println(m.id()+" "+m.name()+" "+m.mobNo()));

        System.out.println("Sort by name Desc");
        emp.stream()
                .sorted((m1,m2)-> m2.name().compareTo(m1.name()))
                .forEach(name-> System.out.println(name.id()+" "+name.name()+" "+name.mobNo()));


        System.out.println("sort by Mobile No in asc order");
        emp.stream()
                .sorted((mb1,mb2)-> Long.compare(mb1.mobNo(), mb2.mobNo()))
                .forEach(mm-> System.out.println(mm.mobNo()+" "+mm.name()+" "+mm.id()));

        System.out.println("Sort by Mobile No in desc order");
        emp.stream()
                .sorted((m1,m2)-> Long.compare(m2.mobNo(), m1.mobNo()))
                .forEach(mm-> System.out.println(mm.mobNo()+" "+mm.name()+" "+mm.id()));

        System.out.println("Sort by multiple fields ");
        emp.stream()
                .sorted(Comparator.comparingInt((EmployeeData dd)-> dd.id())
                        .thenComparing(dd-> dd.name()))
                .forEach(mm-> System.out.println(mm.name()+" "+mm.id()+" "+mm.mobNo()));
    }
}
