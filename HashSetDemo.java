import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();

        set.add("Red");
        set.add("Green");
        set.add("Blue");
        set.add("Yellow");
        set.add("Purple");

        System.out.println("Set: " + set);
        System.out.println("Contains Blue? " + set.contains("Blue"));

        set.remove("Yellow");
        System.out.println("After removing Yellow: " + set);

        System.out.println("Size: " + set.size());
        System.out.println("Is Empty? " + set.isEmpty());

        set.add("Black");
        set.add("White");

        System.out.println("Updated Set: " + set);

        set.clear();
        System.out.println("After clear: " + set);
    }
}
