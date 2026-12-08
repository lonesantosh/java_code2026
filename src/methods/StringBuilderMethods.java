package methods;

public class StringBuilderMethods {
    static void main(String[] args) {

        StringBuilder sb = new StringBuilder();
        System.out.println("default capacity :"+sb.capacity());
        sb.append("java");
        System.out.println("after append capacity :"+sb.capacity());
        StringBuilder sb1 = new StringBuilder();
        sb1.ensureCapacity(50);
        System.out.println("default capacity :"+sb1.capacity());
        sb1.append("java");
        System.out.println("after append capacity :"+sb1.capacity());
        sb.insert(4," Developer");
       System.out.println(sb);

        StringBuilder sb2 = new StringBuilder("Java program");
        sb2.replace(5, 12, "Devloper");
        System.out.println(sb2);
        sb2.deleteCharAt(5);
        System.out.println("Delete 5 character: " + sb2);

        sb2.delete(5, 13);
        System.out.println("Delete character from start to end :" + sb2);
        sb2.reverse();
        System.out.println(sb2);

        StringBuilder sb3 = new StringBuilder("welcome");
        System.out.println("Char at given position :" + sb3.charAt(3));
        sb3.setCharAt(3, 'X');
        System.out.println(sb3 + " length: " + sb3.length());

        System.out.println("Index of "+sb3.indexOf("X"));
        System.out.println("Last index of "+sb3.lastIndexOf("m"));

        System.out.println(sb3.getClass().getSimpleName());
        System.out.println("isEmpty :"+sb3.isEmpty());

        System.out.println("Reduces the capacity to match the current length.");
        StringBuilder sb4 = new StringBuilder(100);
        System.out.println("capacity: "+sb4.capacity());
        sb4.append("Hello");
        sb4.trimToSize();
        System.out.println("Now capacity: "+sb4.capacity());

        StringBuilder b1 = new StringBuilder("Java");
        StringBuilder b2 = new StringBuilder("Java");
        StringBuilder b3 = new StringBuilder("Python");

        System.out.println("Zero mean content same -ve length is not same " + b1.compareTo(b2));
        System.out.println(b1.compareTo(b3));
        System.out.println(b3.compareTo(b1));

        System.out.println(b2.append(" Hello ".repeat(3)));
        char ch[] = new char[6];
        b1.getChars(0, 4, ch, 0);
        System.out.println(ch);

        b3.chars().forEach(System.out::println);//return ascii value
        b3.chars().forEach(ch1-> System.out.println((char) ch1));

    }
}
