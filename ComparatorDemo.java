import java.util.*;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class ComparatorDemo {
public static void main(String[] args) {
    ArrayList<Student> list = new ArrayList<>();
    list.add(new Student(3, "Nikhil"));
    list.add(new Student(1, "Amit"));
Collections.sort(list,new Comparator<Student>(){
    public int compare(Student s1, Student s2){
        return s1.name.compareTo(s2.name);
    }

});
 System.out.println("Students sorted by Name (using Comparator):");
        for (Student s : list)
            System.out.println(s.id + " " + s.name);

}    
}
