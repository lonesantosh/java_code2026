package interview;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;

public class SingleTonPatternTest {
    static void main(String[] args) throws Exception{

        SingleTonPattern d1 = SingleTonPattern.getInstance();
        SingleTonPattern d2 = SingleTonPattern.getInstance();

        System.out.println(d1 == d2);//true

        System.out.println("Prevent SingleTonPattern using Reflection");
        Constructor<SingleTonPattern> constructor = SingleTonPattern.class.getDeclaredConstructor();

        constructor.setAccessible(true);
        SingleTonPattern s1 = SingleTonPattern.getInstance();
        SingleTonPattern s2 = constructor.newInstance();
        System.out.println(s1 == s2); // Throw an error Singleton object already created

        System.out.println("Prevent Serialization and Deserialization");
        SingleTonPattern t1 = SingleTonPattern.getInstance();
// Serialize
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("SingleTonPattern.ser"));
        out.writeObject(t1);
        out.close();

// Deserialize
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("SingleTonPattern.ser"));
        SingleTonPattern t2 = (SingleTonPattern) in.readObject();
        in.close();

        System.out.println(t1 == t2); // true

        System.out.println("Prevent Cloning");
        SingleTonPattern p1 = SingleTonPattern.getInstance();

        SingleTonPattern p2 = (SingleTonPattern) p1.clone();

        System.out.println(p1 == p2); // true

    }
}
