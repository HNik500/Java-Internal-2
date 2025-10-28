import java.util.*;

public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(50);
        ts.add(20);
        ts.add(10);
        ts.add(40);
        ts.add(30);

        System.out.println("TreeSet: " + ts);
        System.out.println("First: " + ts.first());
        System.out.println("Last: " + ts.last());
        System.out.println("Higher(20): " + ts.higher(20));
        System.out.println("Lower(40): " + ts.lower(40));

        ts.remove(30);
        System.out.println("After removing 30: " + ts);

        System.out.println("Contains 10? " + ts.contains(10));
        System.out.println("Size: " + ts.size());
        System.out.println("Descending Set: " + ts.descendingSet());
    }
}
