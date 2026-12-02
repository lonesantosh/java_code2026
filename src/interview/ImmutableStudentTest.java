package interview;

import java.util.ArrayList;
import java.util.List;

public class ImmutableStudentTest {
    static void main(String[] args) {

        List<String> skills = new ArrayList<>();
        skills.add("Java");
        skills.add("Spring Boot");

        ImmutableStudent emp = new ImmutableStudent(101, "Santosh", skills);

        System.out.println(emp.getName());
        System.out.println(emp.getSkills());

        skills.add("Kafka"); // Try modifying the original list
        System.out.println(emp.getSkills());
        emp.getSkills().add("Angular");// Try modifying the list returned by getter
    }
}
