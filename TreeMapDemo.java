import java.util.*;

public class TreeMapDemo {
    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(3, "Orange");
        tm.put(1, "Apple");
        tm.put(2, "Banana");
        tm.put(5, "Grapes");
        tm.put(4, "Mango");

        System.out.println("TreeMap: " + tm);
        System.out.println("First Key: " + tm.firstKey());
        System.out.println("Last Key: " + tm.lastKey());
        System.out.println("Higher Key(2): " + tm.higherKey(2));
        System.out.println("Lower Key(4): " + tm.lowerKey(4));

        tm.remove(5);
        System.out.println("After removing key 5: " + tm);

        System.out.println("Contains key 3? " + tm.containsKey(3));
        System.out.println("Contains value 'Mango'? " + tm.containsValue("Mango"));
        System.out.println("Descending Map: " + tm.descendingMap());
    }
}
