import java.util.*;

public class ListIteratorDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Nikhil");
        names.add("Ravi");
        names.add("Sneha");

        ListIterator<String> itr = names .listIterator();

        System.out.println("Forward iteration:");
        while (itr.hasNext())
            System.out.println(itr.next());

        System.out.println("\nBackward iteration:");
        while (itr.hasPrevious())
            System.out.println(itr.previous());
    }
}
