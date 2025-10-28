import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        // 1. add elements
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        list.add("Dates");

        // 2. insert at index
        list.add(2, "Mango");

        // 3. access element
        System.out.println("Element at index 1: " + list.get(1));

        // 4. remove element
        list.remove("Dates");

        // 5. size
        System.out.println("Size: " + list.size());

        // 6. check if contains
        System.out.println("Contains Mango? " + list.contains("Mango"));

        // 7. set element
        list.set(0, "Avocado");

        // 8. iterate
        for (String s : list)
            System.out.println(s);

        // 9. sort
        Collections.sort(list);
        System.out.println("After Sorting: " + list);

        // 10. clear
        list.clear();
        System.out.println("List after clear: " + list);
    }
}
