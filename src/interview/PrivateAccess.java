package interview;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Department{
    private int deptID=111;
    private String deptName="IT";

    private void display() {
        System.out.println("Dept ID: " + deptID);
        System.out.println("Dept Name: " + deptName);
    }
    public void show(){
        display();
    }

    public int getDeptID(){
        return deptID;
    }

    public void setDeptID(int deptID) {
        this.deptID = deptID;
    }
}


public class PrivateAccess {
    static void main(String[] args) throws Exception{

        Department d=new Department();
        //System.out.println(d.deptId);//No access to private variable and method
        d.show();
//1. using getter/setter we can access and modify private filed
        System.out.println(d.getDeptID());
        d.setDeptID(222);
        System.out.println(d.getDeptID());
// 2. use Reflection api to get private variable and method
        Field f=Department.class.getDeclaredField("deptName");
        f.setAccessible(true);
        String name=f.getName();
        System.out.println("Dept name using reflection : "+name);

        Method m=Department.class.getDeclaredMethod("display");
        m.setAccessible(true);
        m.invoke(d);
    }
}
