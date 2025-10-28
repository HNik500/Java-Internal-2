import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");
        map.put(4, "Dates");

        System.out.println("Map: " + map);
        System.out.println("Get key 2: " + map.get(2));

        map.remove(3);
        System.out.println("After removing key 3: " + map);

        System.out.println("Contains key 1? " + map.containsKey(1));
        System.out.println("Contains value 'Apple'? " + map.containsValue("Apple"));

        map.putIfAbsent(5, "Elderberry");
        System.out.println("After putIfAbsent: " + map);

        map.replace(2, "Blueberry");
        System.out.println("After replace: " + map);

        System.out.println("Keys: " + map.keySet());
        System.out.println("Values: " + map.values());
        System.out.println("Entries: " + map.entrySet());
    }
}
