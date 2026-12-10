package exceptions;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Employee {
    private int id = 101;
    private String name = "Santosh";
    public void display () {
        System.out.println("Employee Display Method");
    }
}

public class ReflectionDemo {
    static void main(String[] args) throws  Exception{
        Employee emp = new Employee ();
        Class<?> clazz = emp.getClass(); // Get Class object
        System.out.println("Class Name: " + clazz.getName()); // Get class name
        Field[] fields = clazz.getDeclaredFields(); // Get declared fields
        for (Field field : fields) {
            System.out.println("Field: " + field.getName());
        }

        Method[] methods = clazz.getDeclaredMethods(); // Get declared methods
        for (Method method : methods) {
            System.out.println("Method: " + method.getName());
        }
        Field field = clazz.getDeclaredField("name"); // Access private field
        field.setAccessible(true);
        System.out.println("Name: " + field.get(emp));
        Method method = clazz.getDeclaredMethod("display"); // Invoke method
        method.invoke(emp);

    }
}
