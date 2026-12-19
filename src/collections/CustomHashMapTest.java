package collections;

public class CustomHashMapTest {
    static void main(String[] args) {
        CustomHashMap<Integer, String> map = new CustomHashMap<>();

        map.put(101, "Santosh");
        map.put(102, "Rahul");
        map.put(103, "Jitesh");
        map.put(104, "Aryan");
        map.put(103, "Atish");

        System.out.println("Get: " + map.get(101));
        map.put(101, "Santosh Updated");

        System.out.println("Updated: " + map.get(101));
        map.display();
        map.remove(102);
        System.out.println("Records from map: ");
        map.display();
        System.out.println("Contains 103: " + map.containsKey(103));
        System.out.println("Size: " + map.size());

        System.out.println("Is Empty: " + map.isEmpty());
        map.display();
    }
}
